package com.dezhong.adx.admin.util;

import cn.hutool.core.collection.CollectionUtil;
import com.dezhong.adx.admin.bean.ImageMetaInfo;
import com.dezhong.adx.admin.bean.VideoMetaInfo;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.URL;
import java.sql.Time;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 基于FFmpeg内核来编解码音视频信息；
 * 使用前需手动在运行环境中安装FFmpeg运行程序，然后正确设置FFmpeg运行路径后MediaUtil.java才能正常调用到FFmpeg程序去处理音视频；
 * <p>
 * Author: dreamer-1
 * <p>
 * version: 1.0
 */
@Slf4j
public class MediaUtil {

    /**
     * 可以处理的视频格式
     */
    public final static String[] VIDEO_TYPE = {"MP4", "WMV"};
    /**
     * 可以处理的图片格式
     */
    public final static String[] IMAGE_TYPE = {"JPG", "JPEG", "PNG", "GIF"};
    /**
     * 可以处理的音频格式
     */
    public final static String[] AUDIO_TYPE = {"AAC"};

    /**
     * 视频帧抽取时的默认时间点，第10s（秒）
     * （Time类构造参数的单位:ms）
     */
    private static final Time DEFAULT_TIME = new Time(0, 0, 10);
    /**
     * 视频帧抽取的默认宽度值，单位：px
     */
    private static final int DEFAULT_WIDTH = 320;
    /**
     * 视频帧抽取的默认时长，单位：s（秒）
     */
    private static final int DEFAULT_TIME_LENGTH = 10;
    /**
     * 抽取多张视频帧以合成gif动图时，gif的播放速度
     */
    private static final int DEFAULT_GIF_PLAYTIME = 110;
    /**
     * FFmpeg程序执行路径
     * 当前系统安装好ffmpeg程序并配置好相应的环境变量后，值为ffmpeg可执行程序文件在实际系统中的绝对路径
     */
    //private static String FFMPEG_PATH = "D:\\ffmpeg\\bin\\ffmpeg.exe";

    private static String FFMPEG_PATH = "/usr/bin/ffmpeg";


    private static final Pattern durationPattern;
    private static final Pattern videoStreamPattern;
    private static final Pattern videoFormatPattern;
    private static final Pattern musicStreamPattern;

    static {
        //视频时长正则匹配式
        //用于解析视频及音频的时长等信息时使用；
        //(.*?)表示：匹配任何除\r\n之外的任何0或多个字符，非贪婪模式
        String durationRegex = "Duration: (\\d*?):(\\d*?):(\\d*?)\\.(\\d*?), start: (.*?), bitrate: (\\d*) kb/s.*";
        durationPattern = Pattern.compile(durationRegex);
        //视频流信息正则匹配式
        //用于解析视频详细信息时使用；
        String videoStreamRegex = "Stream #\\d:\\d[(]??\\S*[)]??: Video: (\\S*\\S$?)[^,]*, (.*?), (\\d*)x(\\d*)[^,]*, (\\d*) kb/s, (\\d*[.]??\\d*) fps";
        videoStreamPattern = Pattern.compile(videoStreamRegex);
        // 获取视频格式
        String imageFormatRegex = "Input #\\d, (\\S*) from (\\S*)";
        videoFormatPattern = Pattern.compile(imageFormatRegex);
        //音频流信息正则匹配式
        //用于解析音频详细信息时使用；
        String musicStreamRegex = "Stream #\\d:\\d[(]??\\S*[)]??: Audio: (\\S*\\S$?)(.*), (.*?) Hz, (.*?), (.*?), (\\d*) kb/s";
        musicStreamPattern = Pattern.compile(imageFormatRegex);
    }

    public static void main(String[] args) {
        String s = "Input #0, mov,mp4,m4a,3gp,3g2,mj2, from 'C:\\Users\\Another\\AppData\\Local\\Temp\\tmp2666378832446815599.tmp':";
        Matcher durationMacher = musicStreamPattern.matcher(s);
        if (durationMacher.find()) {
            System.out.println(durationMacher.group(1));
        }
    }

    /**
     * 获取当前多媒体处理工具内的ffmpeg的执行路径
     *
     * @return
     */
    public static String getFFmpegPath() {
        return FFMPEG_PATH;
    }

    /**
     * 设置当前多媒体工具内的ffmpeg的执行路径
     *
     * @param ffmpeg_path ffmpeg可执行程序在实际系统中的绝对路径
     * @return
     */
    public static boolean setFFmpegPath(String ffmpeg_path) {
        if (StringUtil.isEmpty(ffmpeg_path)) {
            log.error("--- 设置ffmpeg执行路径失败，因为传入的ffmpeg可执行程序路径为空！ ---");
            return false;
        }
        File ffmpegFile = new File(ffmpeg_path);
        if (!ffmpegFile.exists()) {
            log.error("--- 设置ffmpeg执行路径失败，因为传入的ffmpeg可执行程序路径下的ffmpeg文件不存在！ ---");
            return false;
        }
        FFMPEG_PATH = ffmpeg_path;
        log.info("--- 设置ffmpeg执行路径成功 --- 当前ffmpeg可执行程序路径为： " + ffmpeg_path);
        return true;
    }

    /**
     * 测试当前多媒体工具是否可以正常工作
     */
    public static boolean isExecutable() {
        File ffmpegFile = new File(FFMPEG_PATH);
        if (!ffmpegFile.exists()) {
            log.error("--- 工作状态异常，因为传入的ffmpeg可执行程序路径下的ffmpeg文件不存在！ ---");
            return false;
        }
        List<String> cmds = new ArrayList<>(1);
        cmds.add("-version");
        String ffmpegVersionStr = executeCommand(cmds);
        if (StringUtil.isEmpty(ffmpegVersionStr)) {
            log.error("--- 工作状态异常，因为ffmpeg命令执行失败！ ---");
            return false;
        }
        log.info("--- 工作状态正常 ---");
        return true;
    }


    /**
     * 执行FFmpeg命令
     *
     * @param commonds 要执行的FFmpeg命令
     * @return FFmpeg程序在执行命令过程中产生的各信息，执行出错时返回null
     */
    public static String executeCommand(List<String> commonds) {
        if (CollectionUtil.isEmpty(commonds)) {
            log.error("--- 指令执行失败，因为要执行的FFmpeg指令为空！ ---");
            return null;
        }
        LinkedList<String> ffmpegCmds = new LinkedList<>(commonds);
        ffmpegCmds.addFirst(FFMPEG_PATH); // 设置ffmpeg程序所在路径
        log.info("--- 待执行的FFmpeg指令为：---" + ffmpegCmds);

        Runtime runtime = Runtime.getRuntime();
        Process ffmpeg = null;
        try {
            // 执行ffmpeg指令
            ProcessBuilder builder = new ProcessBuilder();
            builder.command(ffmpegCmds);
            ffmpeg = builder.start();
            log.info("--- 开始执行FFmpeg指令：--- 执行线程名：" + builder.toString());

            // 取出输出流和错误流的信息
            // 注意：必须要取出ffmpeg在执行命令过程中产生的输出信息，如果不取的话当输出流信息填满jvm存储输出留信息的缓冲区时，线程就回阻塞住
            PrintStream errorStream = new PrintStream(ffmpeg.getErrorStream());
            PrintStream inputStream = new PrintStream(ffmpeg.getInputStream());
            errorStream.start();
            inputStream.start();
            // 等待ffmpeg命令执行完
            ffmpeg.waitFor();

            // 获取执行结果字符串
            String result = errorStream.stringBuffer.append(inputStream.stringBuffer).toString();

            // 输出执行的命令信息
            String cmdStr = Arrays.toString(ffmpegCmds.toArray()).replace(",", "");
            String resultStr = StringUtil.isEmpty(result) ? "【异常】" : "正常";
            log.info("--- 已执行的FFmepg命令： ---" + cmdStr + " 已执行完毕,执行结果： " + resultStr);
            return result;

        } catch (Exception e) {
            log.error("--- FFmpeg命令执行出错！ --- 出错信息： " + e.getMessage());
            return null;

        } finally {
            if (null != ffmpeg) {
                ProcessKiller ffmpegKiller = new ProcessKiller(ffmpeg);
                // JVM退出时，先通过钩子关闭FFmepg进程
                runtime.addShutdownHook(ffmpegKiller);
            }
        }
    }


    /**
     * 解析视频的基本信息（从文件中）
     * <p>
     * 解析出的视频信息一般为以下格式：
     * Input #0, mov,mp4,m4a,3gp,3g2,mj2, from '6.mp4':
     * Duration: 00:00:30.04, start: 0.000000, bitrate: 19031 kb/s
     * Stream #0:0(eng): Video: h264 (Main) (avc1 / 0x31637661), yuv420p(tv, bt709), 1920x1080, 18684 kb/s, 25 fps, 25 tbr, 25k tbn, 50 tbc (default)
     * Stream #0:1(eng): Audio: aac (LC) (mp4a / 0x6134706D), 48000 Hz, stereo, fltp, 317 kb/s (default)
     * <p>
     * 注解：
     * Duration: 00:00:30.04【视频时长】, start: 0.000000【视频开始时间】, bitrate: 19031 kb/s【视频比特率/码率】
     * Stream #0:0(eng): Video: h264【视频编码格式】 (Main) (avc1 / 0x31637661), yuv420p(tv, bt709), 1920x1080【视频分辨率，宽x高】, 18684【视频比特率】 kb/s, 25【视频帧率】 fps, 25 tbr, 25k tbn, 50 tbc (default)
     * Stream #0:1(eng): Audio: aac【音频格式】 (LC) (mp4a / 0x6134706D), 48000【音频采样率】 Hz, stereo, fltp, 317【音频码率】 kb/s (default)
     *
     * @param videoFile 源视频路径
     * @return 视频的基本信息，解码失败时返回null
     */
    public static VideoMetaInfo getVideoMetaInfo(File videoFile) {
        if (null == videoFile || !videoFile.exists()) {
            log.error("--- 解析视频信息失败，因为要解析的源视频文件不存在 ---");
            return null;
        }
        String parseResult = getMetaInfoFromFFmpeg(videoFile);
        Matcher durationMacher = durationPattern.matcher(parseResult);
        Matcher videoStreamMacher = videoStreamPattern.matcher(parseResult);
        Matcher videoFormatMacher = videoFormatPattern.matcher(parseResult);
        //Matcher videoMusicStreamMacher = musicStreamPattern.matcher(parseResult);

        long duration = 0L; // 视频时长
        int videoBitrate = 0; // 视频码率
        String videoFormat = ""; // 视频格式
        Long videoSize = videoFile.length() / 1024; // 视频大小

        String videoEncoder = ""; // 视频编码器
        int videoHeight = 0; // 视频高度
        int videoWidth = 0; // 视频宽度
        float videoFramerate = 0F; // 视频帧率

        //String musicFormat = ""; // 音频格式
        //long samplerate = 0L; // 音频采样率
        //int musicBitrate = 0; // 音频码率

        try {
            // 匹配视频播放时长等信息
            if (durationMacher.find()) {
                long hours = Integer.parseInt(durationMacher.group(1));
                long minutes = Integer.parseInt(durationMacher.group(2));
                long seconds = Integer.parseInt(durationMacher.group(3));
                duration = seconds + minutes * 60L + hours * 60L * 60L;
                videoBitrate = Integer.parseInt(durationMacher.group(6));
            }
            // 匹配视频分辨率等信息
            if (videoStreamMacher.find()) {
                videoEncoder = videoStreamMacher.group(1);
                videoWidth = Integer.parseInt(videoStreamMacher.group(3));
                videoHeight = Integer.parseInt(videoStreamMacher.group(4));
                videoFramerate = Float.parseFloat(videoStreamMacher.group(6));
            }
            if (videoFormatMacher.find()) {
                videoFormat = getFormat(videoFormatMacher.group(1));
            }
            //// 匹配视频中的音频信息
            //if (videoMusicStreamMacher.find()) {
            //    musicFormat = videoMusicStreamMacher.group(1); // 提取音频格式
            //    //String s2 = videoMusicStreamMacher.group(2);
            //    samplerate = Long.parseLong(videoMusicStreamMacher.group(3)); // 提取采样率
            //    //String s4 = videoMusicStreamMacher.group(4);
            //    //String s5 = videoMusicStreamMacher.group(5);
            //    musicBitrate = Integer.parseInt(videoMusicStreamMacher.group(6)); // 提取比特率
            //}
        } catch (Exception e) {
            log.error("--- 解析视频参数信息出错！ --- 错误信息： " + e.getMessage());
            return null;
        }

        // 封装视频信息
        VideoMetaInfo videoMetaInfo = new VideoMetaInfo();
        videoMetaInfo.setFormat(videoFormat);
        videoMetaInfo.setSize(videoSize);
        videoMetaInfo.setBitRate(videoBitrate);
        videoMetaInfo.setDuration(duration);
        videoMetaInfo.setEncoder(videoEncoder);
        videoMetaInfo.setFrameRate(videoFramerate);
        videoMetaInfo.setHeight(videoHeight);
        videoMetaInfo.setWidth(videoWidth);
        return videoMetaInfo;
    }

    /**
     * 获取视频的基本信息（链接）
     *
     * @param videoUrl 源视频流路径
     * @return 视频的基本信息，解码失败时返回null
     */
    public static VideoMetaInfo getVideoMetaInfo(String videoUrl) {
        VideoMetaInfo videoInfo;
        try {
            File file = File.createTempFile("tmp", null);
            if (!file.exists()) {
                return null;
            }
            URL uri = new URL(videoUrl);
            FileUtils.copyInputStreamToFile(uri.openStream(), file);
            videoInfo = getVideoMetaInfo(file);
            file.deleteOnExit();
            return videoInfo;
        } catch (Exception e) {
            log.error("--- 从流中获取视频基本信息出错 --- 错误信息： " + e.getMessage());
            return null;
        }
    }


    /**
     * 获取图片的基本信息（从url）
     *
     * @param imageUrl 源图片路径
     * @return 图片的基本信息，获取信息失败时返回null
     */
    public static ImageMetaInfo getImageInfo(String imageUrl) {
        BufferedImage image;
        ImageMetaInfo imageInfo = new ImageMetaInfo();
        try {
            URL uri = new URL(imageUrl);
            imageInfo.setSize((long) (uri.openStream().available() / 1024));
            image = ImageIO.read(uri.openStream());
            imageInfo.setWidth(image.getWidth());
            imageInfo.setHeight(image.getHeight());
            ImageInputStream iis = ImageIO.createImageInputStream(uri.openStream());
            Iterator<ImageReader> imageReaders = ImageIO.getImageReaders(iis);
            ImageReader reader = imageReaders.next();
            imageInfo.setFormat(reader.getFormatName());
            return imageInfo;
        } catch (Exception e) {
            log.error("--- 获取图片的基本信息失败 --- 错误信息： " + e.getMessage());
            return null;
        }
    }

    /**
     * 获取图片的基本信息 （从文件中）
     *
     * @param imageFile 源图片路径
     * @return 图片的基本信息，获取信息失败时返回null
     */
    public static ImageMetaInfo getImageInfo(File imageFile) {
        BufferedImage image;
        ImageMetaInfo imageInfo = new ImageMetaInfo();
        try {
            if (null == imageFile || !imageFile.exists()) {
                return null;
            }
            image = ImageIO.read(imageFile);
            imageInfo.setWidth(image.getWidth());
            imageInfo.setHeight(image.getHeight());
            imageInfo.setSize(imageFile.length());
            imageInfo.setFormat(getFormat(imageFile));
            return imageInfo;
        } catch (Exception e) {
            log.error("--- 获取图片的基本信息失败 --- 错误信息： " + e.getMessage());
            return null;
        }
    }

    /**
     * 检查文件类型是否是给定的类型
     *
     * @param inputFile   源文件
     * @param givenFormat 指定的文件类型；例如：{"MP4", "AVI"}
     */
    public static boolean isGivenFormat(File inputFile, String[] givenFormat) {
        if (null == inputFile || !inputFile.exists()) {
            log.error("--- 无法检查文件类型是否满足要求，因为要检查的文件不存在 --- 源文件： " + inputFile);
            return false;
        }
        if (null == givenFormat || givenFormat.length <= 0) {
            log.error("--- 无法检查文件类型是否满足要求，因为没有指定的文件类型 ---");
            return false;
        }
        String fomat = getFormat(inputFile);
        return isLegalFormat(fomat, givenFormat);
    }

    /**
     * 使用FFmpeg的"-i"命令来解析视频信息
     *
     * @param inputFile 源媒体文件
     * @return 解析后的结果字符串，解析失败时为空
     */
    public static String getMetaInfoFromFFmpeg(File inputFile) {
        if (inputFile == null || !inputFile.exists()) {
            throw new RuntimeException("源媒体文件不存在，源媒体文件路径： ");
        }
        List<String> commond = new ArrayList<>();
        commond.add("-i");
        commond.add(inputFile.getAbsolutePath());
        return MediaUtil.executeCommand(commond);
    }

    /**
     * 检测视频格式是否合法
     */
    private static boolean isLegalFormat(String format, String[] formats) {
        for (String item : formats) {
            if (item.equals(format.toUpperCase())) {
                return true;
            }
        }
        return false;
    }


    /**
     * 获取指定文件的后缀名
     */
    private static String getFormat(File file) {
        String fileName = file.getName();
        return fileName.substring(fileName.indexOf(".") + 1);
    }

    private static String getFormat(String info) {
        if (StringUtil.isEmpty(info)) {
            return "";
        }
        // info =  mov,mp4,m4a,3gp,3g2,mj2,
        if (info.contains("mp4")) {
            return "mp4";
        } else if (info.contains("avi")) {
            return "avi";
        } else if (info.contains("flv")) {
            return "flv";
        } else if (info.contains("mpeg")) {
            return "mpeg";
        } else if (info.contains("wmv")) {
            return "wmv";
        } else if (info.contains("asf")) {
            return "asf";
        } else if (info.contains("rmvb")) {
            return "rmvb";
        } else if (info.contains("mkv")) {
            return "mkv";
        } else if (info.contains("mpg")) {
            return "mpg";
        }
        return "";
    }


    /**
     * 在程序退出前结束已有的FFmpeg进程
     */
    private static class ProcessKiller extends Thread {
        private final Process process;

        public ProcessKiller(Process process) {
            this.process = process;
        }

        @Override
        public void run() {
            this.process.destroy();
            log.info("--- 已销毁FFmpeg进程 --- 进程名： " + process.toString());
        }
    }


    /**
     * 用于取出ffmpeg线程执行过程中产生的各种输出和错误流的信息
     */
    static class PrintStream extends Thread {
        InputStream inputStream;
        BufferedReader bufferedReader = null;
        StringBuffer stringBuffer = new StringBuffer();

        public PrintStream(InputStream inputStream) {
            this.inputStream = inputStream;
        }

        @Override
        public void run() {
            try {
                if (null == inputStream) {
                    log.error("--- 读取输出流出错！因为当前输出流为空！---");
                }
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                String line;
                while ((line = bufferedReader.readLine()) != null) {
                    log.info(line);
                    stringBuffer.append(line);
                }
            } catch (Exception e) {
                log.error("--- 读取输入流出错了！--- 错误信息：" + e.getMessage());
            } finally {
                try {
                    if (null != bufferedReader) {
                        bufferedReader.close();
                    }
                    if (null != inputStream) {
                        inputStream.close();
                    }
                } catch (IOException e) {
                    log.error("--- 调用PrintStream读取输出流后，关闭流时出错！---");
                }
            }
        }
    }
}

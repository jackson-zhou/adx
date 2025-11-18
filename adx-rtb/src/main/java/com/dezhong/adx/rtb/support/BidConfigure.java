package com.dezhong.adx.rtb.support;

import lombok.Data;

import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import jakarta.xml.bind.DatatypeConverter;
import java.nio.charset.StandardCharsets;

/**
 * @author by cjf on 2021/08/12.
 */
@Data
public class BidConfigure {

    public static final SecretKey didiEKey = new SecretKeySpec("DsuPBkAbDaYgdTIEAWwiJWKqphHQCpZe".getBytes(StandardCharsets.UTF_8), "HmacSHA1");
    public static final SecretKey didiIKey = new SecretKeySpec("lLgOietHpoaMcrcMzPtppArAoxQcHHBO".getBytes(StandardCharsets.UTF_8), "HmacSHA1");

    public static final SecretKey zuiyouIKey = new SecretKeySpec("0405b0452183bc4ea506d848d89d356c".getBytes(StandardCharsets.UTF_8), "HmacSHA1");
    public static final SecretKey zuiyouEKey = new SecretKeySpec("e6bb997dc4dde1382926283a2c282a72".getBytes(StandardCharsets.UTF_8), "HmacSHA1");

    public static final SecretKey dspZuiYouEKey = new SecretKeySpec("f47129dc6c0deb918c5d977385463c36".getBytes(StandardCharsets.UTF_8), "HmacSHA1");
    public static final SecretKey dspZuiYouIKey = new SecretKeySpec("cc7d391f72da648a65b33eb3d84bbcba".getBytes(StandardCharsets.UTF_8), "HmacSHA1");

    public static final SecretKey juLangEKey = new SecretKeySpec("8f1dd415a672c54c1dd295201cb6334a".getBytes(StandardCharsets.UTF_8), "HmacSHA1");
    public static final SecretKey juLangIKey = new SecretKeySpec("0a4b74ad404e5c8ba961ec009af01c5d".getBytes(StandardCharsets.UTF_8), "HmacSHA1");

    public static final SecretKey wpsEkey = new SecretKeySpec("kingsoft".getBytes(StandardCharsets.UTF_8), "HmacSHA1");
    public static final SecretKey wpsIkey = new SecretKeySpec("adx".getBytes(StandardCharsets.UTF_8), "HmacSHA1");

    public static final SecretKey  guoRanEkey = new SecretKeySpec("yoxrcflhlmvfge7c3jcpv69ybkgp2zbs".getBytes(StandardCharsets.UTF_8), "HmacSHA1");
    public static final SecretKey  guoRanIkey = new SecretKeySpec("6ddlnfma9surnejcfnf3t0tz3dcqazza".getBytes(StandardCharsets.UTF_8), "HmacSHA1");

    public static final SecretKey youXuanEkey = new SecretKeySpec("ZGRlODRlMzdlODliZTI1YTA4NWNmOTFjZWY4MGNmZTI".getBytes(StandardCharsets.UTF_8), "HmacSHA1");
    public static final SecretKey youXuanIkey = new SecretKeySpec("ZDcxN2Y1OTNjYjEyOWQwNDZlZWUyMmZmYWQyM2Y1YWU".getBytes(StandardCharsets.UTF_8), "HmacSHA1");

    public static final SecretKey woHongEkey = new SecretKeySpec("ZS-DraBUUVeht_sMDgn1".getBytes(StandardCharsets.UTF_8), "HmacSHA1");
    public static final SecretKey woHongIkey = new SecretKeySpec("vQo9-4KtlcXmPhWaYvc8".getBytes(StandardCharsets.UTF_8), "HmacSHA1");

    public static final SecretKey meiTuEkey = new SecretKeySpec("ce7a8033fc93417e88dddabf34cc703f".getBytes(StandardCharsets.UTF_8), "HmacSHA1");
    public static final SecretKey meiTuIkey = new SecretKeySpec("be980f628658b114d500a322eb222dec".getBytes(StandardCharsets.UTF_8), "HmacSHA1");

    public static final SecretKey ruiShiEkey = new SecretKeySpec("b8459ad37b619125b7125026d8005f5a".getBytes(StandardCharsets.UTF_8), "HmacSHA1");
    public static final SecretKey ruiShiIkey = new SecretKeySpec("77c589c81cd026c8170bbf7c1a16c857".getBytes(StandardCharsets.UTF_8), "HmacSHA1");

    public static final SecretKey youTuiEkey = new SecretKeySpec("e7c43d1f0b2169f87f65582d8c46453d".getBytes(StandardCharsets.UTF_8), "HmacSHA1");
    public static final SecretKey youTuiIkey = new SecretKeySpec("0eff60659338efa2b25b8668ce18c3fb".getBytes(StandardCharsets.UTF_8), "HmacSHA1");

    public static final SecretKey meiTuMaxEkey = new SecretKeySpec("ce7a8033fc93417e88dddabf34cc703f".getBytes(StandardCharsets.UTF_8), "HmacSHA1");
    public static final SecretKey meiTuMaxIkey = new SecretKeySpec("be980f628658b114d500a322eb222dec".getBytes(StandardCharsets.UTF_8), "HmacSHA1");

    public static final SecretKey fanWeiEkey = new SecretKeySpec("R1AwN42x91DbLsUmbobWkeW1qpqAa1gs".getBytes(StandardCharsets.UTF_8), "HmacSHA1");
    public static final SecretKey fanWeiIkey = new SecretKeySpec("rgf6aWtZNw1YeLA7zcSa7pQnU8ovyKdg".getBytes(StandardCharsets.UTF_8), "HmacSHA1");

    public static final SecretKey aiQiYiEkey = new SecretKeySpec("12b69a90a3c74f0d92292e1fd1dd18c0".getBytes(StandardCharsets.UTF_8), "HmacSHA1");
    public static final SecretKey aiQiYiIkey = new SecretKeySpec("96a4fd1d0f854c128beff395f0214db8".getBytes(StandardCharsets.UTF_8), "HmacSHA1");

    public static final SecretKey youyouEkey = new SecretKeySpec("YqXPuzTpvB5EoUy0nnYV1YKznjKJgo67".getBytes(StandardCharsets.UTF_8), "HmacSHA1");
    public static final SecretKey youyouIkey = new SecretKeySpec("dX5JyLAdqFGiTt9owjAceB6pk0uwffW2".getBytes(StandardCharsets.UTF_8), "HmacSHA1");

    public static final SecretKey sanLiuLingEkey = new SecretKeySpec(DatatypeConverter.parseHexBinary("29e929c64084196c84cd7b1b7e27d159ceec71e910ba5f44514d5df9b1979052"), "HmacSHA1");
    public static final SecretKey sanLiuLingIkey = new SecretKeySpec(DatatypeConverter.parseHexBinary("d6a1cb26d26b1fcb3d39a0703ca7f08393978a35ec5053687c590ace0790e121"), "HmacSHA1");

    public static final SecretKey baiDuEkey = new SecretKeySpec(DatatypeConverter.parseHexBinary("031eea00000f583e0e18950f000f583e0e18c8ba000f583e0e18cacc0ae11f71"), "HmacSHA1");
    public static final SecretKey baiDuIkey = new SecretKeySpec(DatatypeConverter.parseHexBinary("031eea00000f583e0e192eaa000f583e0e193077000f583e0e1931c78d5c6dbe"), "HmacSHA1");

    public static final SecretKey mangTuoNewEkey = new SecretKeySpec("b8459ad37b619125b7125026d8005f5a".getBytes(StandardCharsets.UTF_8), "HmacSHA1");
    public static final SecretKey mangTuoNewIkey = new SecretKeySpec("77c589c81cd026c8170bbf7c1a16c857".getBytes(StandardCharsets.UTF_8), "HmacSHA1");

    public static final SecretKey fangGeEkey = new SecretKeySpec("mdEnAYVNifK3HbkDBi1eHW7jk9RWISFM".getBytes(StandardCharsets.UTF_8), "HmacSHA1");
    public static final SecretKey fangGeIkey = new SecretKeySpec("DPCA61YZKDyj1yT1f2QTh7jsFTRGw1Ow".getBytes(StandardCharsets.UTF_8), "HmacSHA1");
}

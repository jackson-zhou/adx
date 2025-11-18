package com.dezhong.adx.rtb.support;


import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * 非线程安全计数器
 *
 * @author by cjf on 2020/10/13.
 */
public class Counter<T> {

    private final HashMap<T, MutableInteger> counter = new HashMap<>();

    public void add(T t) {
        MutableInteger last = counter.get(t);
        if (last == null) {
            //counter.put(t, new MutableInteger());
            synchronized(counter) {
                counter.put(t, new MutableInteger());
            }
        } else {
            last.set(last.get() + 1);
        }
    }

    public void add(T t, int count) {
        MutableInteger last = counter.get(t);
        if (last == null) {
            //counter.put(t, new MutableInteger(count));
            synchronized(counter){
                counter.put(t, new MutableInteger(count));
            }
        } else {
            last.set(last.get() + count);
        }
    }

    public void addAll(List<T> list) {
        list.forEach(this::add);
    }

    public int get(T t) {
        return counter.get(t).val;
    }

    public Map<T, Integer> getAll() {
       /* Map<T, Integer> ret = new HashMap<>();
        counter.forEach((key, value) -> ret.put(key, value.val));
        return ret;*/
        Map<T, Integer> ret = new HashMap<>();
        synchronized (counter){
            Iterator<Map.Entry<T, MutableInteger>> iterator = counter.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<T, MutableInteger> entry = iterator.next();
                ret.put(entry.getKey(),entry.getValue().val);
            }
        }
        return ret;
    }

    public void clear() {
        counter.clear();
    }


    public static final class MutableInteger {

        private int val;

        MutableInteger() {
            this.val = 1;
        }

        MutableInteger(int val) {
            this.val = val;
        }

        public int get() {
            return this.val;
        }

        void set(int i) {
            this.val = i;
        }
    }
}

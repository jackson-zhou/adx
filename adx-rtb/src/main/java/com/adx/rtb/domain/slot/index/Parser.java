package com.adx.rtb.domain.slot.index;

/**
 * 索引解析器基类
 */
public abstract class Parser {
    public Parser() {
        IndexDataLoader.register(this);
    }
    
    public abstract void initParser();
}


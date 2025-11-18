package com.dezhong.adx.rtb.index;

public abstract class Parser {

    public Parser() {
        IndexDataLoader.register(this);
    }

    public abstract void initParser();
}

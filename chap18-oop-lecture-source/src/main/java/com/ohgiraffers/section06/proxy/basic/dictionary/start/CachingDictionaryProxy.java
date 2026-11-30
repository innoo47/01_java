package com.ohgiraffers.section06.proxy.basic.dictionary.start;

import java.util.HashMap;
import java.util.Map;

// TODO 단계 1: implements Dictionary를 붙이고, Dictionary 필드 target·생성자·target에게 그대로 넘기는 meaning(String word)를 만든다
public class CachingDictionaryProxy implements Dictionary {

    Dictionary target;
    private Map<String, String> cache = new HashMap<>();

    public CachingDictionaryProxy(Dictionary target) {
        this.target = target;
    }

    @Override
    public String meaning(String word) {
        if(!cache.containsKey(word)){
            cache.put(word, target.meaning(word));
        }
        return cache.get(word);
    }

    // TODO 단계 3: 찾은 뜻을 기억할 Map<String, String> cache 필드를 만든다

    // TODO 단계 4: meaning에서 cache에 없는 단어만 target에게 묻고, 받은 뜻을 cache에 넣은 뒤 cache의 값을 돌려준다

}
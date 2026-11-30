package com.ohgiraffers.section06.proxy.basic.dictionary.start;

public class Application {

    public static void main(String[] args) {

        /* 같은 단어를 다시 찾아도 매번 원격 사전에 묻는다. */
        RemoteDictionary remote = new RemoteDictionary();
        // TODO 단계 2: remote 대신 new CachingDictionaryProxy(remote)를 넘긴다
        Dictionary dictionary = new CachingDictionaryProxy(remote);

        System.out.println("apple: " + dictionary.meaning("apple"));
        System.out.println("book: " + dictionary.meaning("book"));
        System.out.println("apple: " + dictionary.meaning("apple"));
        System.out.println("apple: " + dictionary.meaning("apple"));
        System.out.println("원격 호출 수: " + remote.getCallCount());
    }
}
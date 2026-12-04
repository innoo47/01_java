package com.ohgiraffers.section12.dependency.basic.assembly.start;

public class ReviewService {

    private Logger logger;



    public ReviewService(Logger logger) {
        this.logger = logger;
    }

    public void ask() {
        logger.log("리뷰 요청");
    }
}
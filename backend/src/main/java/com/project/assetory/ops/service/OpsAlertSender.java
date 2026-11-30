package com.project.assetory.ops.service;

/**
 * 운영 알림 전송 채널 (확장 지점 — AGENTS 8장). 지금 구현은 디스코드 웹훅 하나
 */
public interface OpsAlertSender {

    /** 보낼 곳이 설정돼 있는지 — false면 보내지 않는다 */
    boolean isEnabled();

    /** @return 보냈으면 true. 실패 · 타임아웃은 예외 없이 false */
    boolean send(String content);
}

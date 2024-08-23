package com.dashuai.modbus.util;

/**
 * <p>
 *
 * </p>
 *
 * @author 苏州QM
 * @date 2024/4/30
 */
public class CheckUtil {

    public static void checkIPAndPort(String ip, int port) {

        String regex = "^((25[0-5]|2[0-4]\\d|[01]?\\d\\d?)\\.){3}(25[0-5]|2[0-4]\\d|[01]?\\d\\d?)$";
        if (!ip.matches(regex)) {
            // TODO 抛异常
        }

        if (port < 0 || port > 65535) {
            // TODO 抛异常
        }
    }
}

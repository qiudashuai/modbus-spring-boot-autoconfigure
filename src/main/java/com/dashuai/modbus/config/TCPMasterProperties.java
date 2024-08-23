package com.dashuai.modbus.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author QM
 * @date 2023/7/28
 */
@ConfigurationProperties(prefix = TCPMasterProperties.MODBUS_TCP_MASTER_PREFIX)
public class TCPMasterProperties {

    // TODO 暂时只做一个 TCP 连接类型，其他后续在做，RTU，到时候可以在新增一个类型项，叫 连接类型 0=串口、1=网口等等

    // TODO 后面将这个配置区分成 master 和 slave
    public static final String MODBUS_TCP_MASTER_PREFIX = "modbus.tcp.master";

    private List<String> ips = new ArrayList<>();

    private List<Integer> ports = new ArrayList<>();

    private String defaultIp = getLocalHost();

    private int defaultPort = 502;


    private String getLocalHost() {

        String hostAddress = "127.0.0.1";
        try {
            hostAddress = InetAddress.getLocalHost().getHostAddress();
        } catch (UnknownHostException e) {
            e.printStackTrace();
        }
        return hostAddress;
    }


    public TCPMasterProperties() {
    }

    public TCPMasterProperties(String defaultIp, int defaultPort , List<String> ips, List<Integer> ports) {

        this.defaultIp = defaultIp;
        this.defaultPort = defaultPort;
        this.ips = ips;
        this.ports = ports;
    }

    public String getDefaultIp() {
        return defaultIp;
    }

    public void setDefaultIp(String defaultIp) {
        this.defaultIp = defaultIp;
    }

    public int getDefaultPort() {
        return defaultPort;
    }

    public void setDefaultPort(int defaultPort) {
        this.defaultPort = defaultPort;
    }

    public List<String> getIps() {
        return ips;
    }

    public void setIps(List<String> ips) {
        this.ips = ips;
    }

    public List<Integer> getPorts() {
        return ports;
    }

    public void setPorts(List<Integer> ports) {
        this.ports = ports;
    }

    @Override
    public String toString() {
        return "ModbusTCPProperties{" +
                "ips='" + ips + '\'' +
                ", ports=" + ports +
                '}';
    }
}

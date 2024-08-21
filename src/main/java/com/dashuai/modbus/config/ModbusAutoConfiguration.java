package com.dashuai.modbus.config;

import com.dashuai.modbus.core.ModbusTCPMaster;
import com.dashuai.modbus.util.CheckUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import java.util.List;

/**
 * <p>
 *
 * </p>
 *
 * @author QM
 * @date 2023/7/28
 */
@EnableConfigurationProperties(ModbusTCPProperties.class)
@AutoConfigureOrder
public class ModbusAutoConfiguration {
    // TODO AutoConfigureOrder 这个注解存疑
    // TODO 增加一个根据相关配置是否存在注解，来决定此配置类是否生效
    // TODO 考虑新增一个配置字段，用于限制最大的master数量

    @Autowired
    private ModbusTCPProperties properties;


    @Bean
    public ModbusTCPMaster ModbusTCPMaster() {

        final List<String> ips = properties.getIps();
        final List<Integer> ports = properties.getPorts();
        final String defaultIp = properties.getDefaultIp();
        final int defaultPort = properties.getDefaultPort();

        checkTCPMasterParameter(defaultIp, defaultPort, ips, ports);
        System.out.println("我执行了 ModbusAutoConfiguration 的 modbusTCPTemplate 方法");

        return new ModbusTCPMaster(defaultIp, defaultPort, ips, ports);
    }

    private void checkTCPMasterParameter(String defaultIp, int defaultPort, List<String> ips, List<Integer> ports) {

        CheckUtil.checkIPAndPort(defaultIp, defaultPort);

        if (ips.size() != ports.size()) {
            // TODO 抛异常，程序启动失败
        }

        // TODO 还需要校验ip和端口的格式和范围   已完成
        for (int i = 0; i < ips.size(); i++) {
            final String ip = ips.get(i);
            final Integer port = ports.get(i);
            CheckUtil.checkIPAndPort(ip, port);
        }

        if (ips.size() == 0) {
            // TODO 给出一个警告的日志，说你 master 配置的个数为0，如果没有需求使用则可忽略此警告
        }


    }

    // TODO ModbusTCPMaster，正在做，待完善的有：ModbusTCPSlave、ModbusRTUMaster、ModbusRTUSlave

}

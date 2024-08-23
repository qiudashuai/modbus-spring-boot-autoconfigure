package com.dashuai.modbus.core.master;

import com.dashuai.modbus.param.BatchReadParam;
import com.serotonin.modbus4j.exception.ErrorResponseException;
import com.serotonin.modbus4j.exception.ModbusTransportException;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *
 * </p>
 *
 * @author QM
 * @date 2024/4/29
 */
public interface ModbusBaseTCPMaster extends ModbusBaseMaster {


    Boolean readCoilStatus(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException;

    Boolean readInputStatus(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException;

    Number readHoldingRegister(String ip, int port, int slaveId, int offset, int dataType) throws ModbusTransportException, ErrorResponseException;

    <T> T readHoldingRegister(String ip, int port, int slaveId, int offset, int dataType, Class<T> returnType) throws ModbusTransportException, ErrorResponseException;

    Number readInputRegisters(String ip, int port, int slaveId, int offset, int dataType) throws ModbusTransportException, ErrorResponseException;

    <T> T readInputRegisters(String ip, int port, int slaveId, int offset, int dataType, Class<T> returnType) throws ModbusTransportException, ErrorResponseException;

    Short read03Short(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException;

    Short read03UnsignedShort(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException;

    Integer read03Int(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException;

    Integer read03IntInverse(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException;

    Integer read03IntUnsigned(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException;

    Integer read03IntUnsignedInverse(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException;

    Long read03Long(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException;

    Long read03LongInverse(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException;

    Long read03LongUnsigned(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException;

    Long read03LongUnsignedInverse(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException;

    Float read03FloatABCD(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException;

    Float read03Float(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException;

    Float read03FloatCDAB(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException;

    Float read03FloatInverse(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException;

    Double read03DoubleABCDEFGH(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException;

    Double read03Double(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException;

    Double read03DoubleGHEFCDAB(String ip, int port, int slaveId, int offset) throws ErrorResponseException, ModbusTransportException;

    Double read03DoubleInverse(String ip, int port, int slaveId, int offset) throws ModbusTransportException, ErrorResponseException;

    <T> Map<Integer, T> batchRead(String ip, int port, int slaveId, List<Integer> offsetList, int dataType, Class<T> returnType)
            throws ErrorResponseException, ModbusTransportException;

    <T> Map<Integer, T> batchRead(String ip, int port, List<BatchReadParam> batchReadParamList, int dataType, Class<T> returnType)
            throws ErrorResponseException, ModbusTransportException;

    boolean writeCoil(String ip, int port, int slaveId, int writeOffset, boolean writeValue)
            throws ModbusTransportException;

    boolean batchWriteCoil(String ip, int port, int slaveId, int startOffset, boolean[] writeValueArr)
            throws ModbusTransportException;

    boolean writeRegister(String ip, int port, int slaveId, int writeOffset, short writeValue)
            throws ModbusTransportException;

    boolean batchWriteRegister(String ip, int port, int slaveId, int startOffset, short[] writeValueArr)
            throws ModbusTransportException;

    void writeHoldingRegister(String ip, int port, int slaveId, int offset, Number value, int dataType)
            throws ModbusTransportException, ErrorResponseException;
}

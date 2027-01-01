package com.itxinfei.pay.merchant.service;

import com.itxinfei.pay.common.domain.BusinessException;

/**
 * @author itxinfei（心飞为你飞）
 * @version 1.0
 **/
public interface FileService {

    /**
     *  上传文件
     * @param bytes 文件字节数组
     * @param fileName 文件名
     * @return  文件访问路径（绝对的url）
     * @throws BusinessException
     */
    public String upload(byte[] bytes,String fileName) throws BusinessException;
}

package com.tiaokeji.common.security.service;

import com.tiaokeji.common.security.domain.AuthClient;
import com.tiaokeji.common.security.exception.ClientNotFoundException;


/**
 * 客户端详情适配器。用户在开启客户端认证的时候，加载客户端的jwt配置
 */
public interface AuthClientServiceAdapter {

    AuthClient loadClientByKey(String clientKey) throws ClientNotFoundException;

}

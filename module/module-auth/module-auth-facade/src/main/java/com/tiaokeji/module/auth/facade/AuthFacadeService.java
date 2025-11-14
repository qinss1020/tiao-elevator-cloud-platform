package com.tiaokeji.module.auth.facade;

import com.tiaokeji.common.core.util.MapstructUtils;
import com.tiaokeji.module.auth.bo.UsernamePasswordLoginRequestBo;
import com.tiaokeji.module.auth.core.bo.LoginResultBo;
import com.tiaokeji.module.auth.dto.LoginParamsDto;
import com.tiaokeji.module.auth.core.AuthenticationManager;
import com.tiaokeji.module.auth.vo.LoginResultVo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthFacadeService {

    private final AuthenticationManager authenticationManager;


    /**
     * 通用登录入口
     * @param loginParamsDto 登录参数Dto
     * @return 返回登录结果Vo
     */
    public LoginResultVo login(LoginParamsDto loginParamsDto){
        UsernamePasswordLoginRequestBo loginParamsBo = MapstructUtils.convert(loginParamsDto, UsernamePasswordLoginRequestBo.class);
        LoginResultBo authentication = authenticationManager.authentication(loginParamsBo);
        return MapstructUtils.convert(authentication, LoginResultVo.class);
    }







}

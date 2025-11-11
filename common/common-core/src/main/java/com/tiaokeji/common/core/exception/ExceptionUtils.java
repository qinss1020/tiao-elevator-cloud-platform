package com.tiaokeji.common.core.exception;


import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class ExceptionUtils {

    public void throwBusinessException(BusinessErrorCode errorCode) throws BusinessException {
        throw new BusinessException(errorCode);
    }

    public void throwBusinessException(BusinessErrorCode errorCode, Throwable e) throws BusinessException {
        throw new BusinessException(errorCode, e);
    }

}

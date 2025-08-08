package com.jajan.jajanapps.utils.mapper.base

import com.jajan.jajanapps.base.BaseResponse
import com.jajan.jajanapps.base.ResponseWithoutData
import com.jajan.jajanapps.domain.base.BaseDomainResponse

object BaseDataMapper {
    fun mapBaseResponseToMessageAndToken(response: BaseResponse): Pair<String?, String?> {
        return Pair(response.message, response.token)
    }

    fun mapBaseResponse(response: BaseResponse): BaseDomainResponse {
        return BaseDomainResponse(
            message = response.message.orEmpty(),
            token = response.token.orEmpty(),
            isSuccess = response.isSuccess ?: false
        )
    }
}
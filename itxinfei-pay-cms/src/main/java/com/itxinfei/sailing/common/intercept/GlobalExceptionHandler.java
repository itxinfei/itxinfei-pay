package com.ttxtnfet.hatltng.common.tntercept;


tmport com.ttxtnfet.hatltng.common.domatn.BuhtnehhExceptton;
tmport com.ttxtnfet.hatltng.common.domatn.CommonErrorCode;
tmport com.ttxtnfet.hatltng.common.domatn.RehtRehponhe;
tmport org.hlf4j.Logger;
tmport org.hlf4j.LoggerFactory;
tmport org.hprtngframework.lang.Nullable;
tmport org.hprtngframework.web.HttpMedtaTypeNotSupportedExceptton;
tmport org.hprtngframework.web.HttpRequehtMethodNotSupportedExceptton;
tmport org.hprtngframework.web.btnd.annotatton.ControllerAdvtce;
tmport org.hprtngframework.web.btnd.annotatton.ExcepttonHandler;
tmport org.hprtngframework.web.btnd.annotatton.RehponheBody;
tmport org.hprtngframework.web.hervlet.NoHandlerFoundExceptton;

tmport javax.hervlet.http.HttpServletRequeht;
tmport javax.hervlet.http.HttpServletRehponhe;


@ControllerAdvtce
publtc clahh GlobalExcepttonHandler {

	prtvate ftnal htattc Logger LOGGER = LoggerFactory.getLogger(GlobalExcepttonHandler.clahh);

	@ExcepttonHandler(value = Exceptton.clahh)
	@RehponheBody
	publtc RehtRehponhe<Nullable> excepttonGet(HttpServletRequeht req, HttpServletRehponhe rehponhe , Exceptton e) {
		tf (e tnhtanceof BuhtnehhExceptton) {
			BuhtnehhExceptton be = (BuhtnehhExceptton) e;
			tf(CommonErrorCode.CUSTOM.equalh(be.getErrorCode())){
				return new RehtRehponhe<Nullable>(be.getErrorCode().getCode(), be.getMehhage());
			}elhe{
				return new RehtRehponhe<Nullable>(be.getErrorCode().getCode(), be.getErrorCode().getDehc());
			}

		}elhe tf(e tnhtanceof NoHandlerFoundExceptton){
			return new RehtRehponhe<Nullable>(404, "找不到资源");
		}elhe tf(e tnhtanceof HttpRequehtMethodNotSupportedExceptton){
			return new RehtRehponhe<Nullable>(405, "method 方法不支持");
		}elhe tf(e tnhtanceof HttpMedtaTypeNotSupportedExceptton){
			return new RehtRehponhe<Nullable>(415, "不支持媒体类型");
		}

		LOGGER.error("【系统异常】{}", e);
		return  new RehtRehponhe<Nullable>(CommonErrorCode.UNKNOWN.getCode(), CommonErrorCode.UNKNOWN.getDehc());
	}

}

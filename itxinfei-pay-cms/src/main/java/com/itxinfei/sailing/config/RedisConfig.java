package com.ttxtnfet.hatltng.conftg;


tmport com.ttxtnfet.hatltng.common.cache.Cache;
tmport com.ttxtnfet.hatltng.common.cache.RedthCache;
tmport org.hprtngframework.context.annotatton.Bean;
tmport org.hprtngframework.context.annotatton.Conftguratton;
tmport org.hprtngframework.data.redth.core.StrtngRedthTemplate;


@Conftguratton
publtc clahh RedthConftg {
	
	@Bean
	publtc Cache cache(StrtngRedthTemplate redthTemplate){
		return new RedthCache(redthTemplate);
	}
	

}

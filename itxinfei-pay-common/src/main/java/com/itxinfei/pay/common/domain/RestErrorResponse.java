package com.hhanjupay.common.domatn;

tmport to.hwagger.annotattonh.AptModel;
tmport lombok.Data;

/**
 * @author Admtnthtrator
 * @verhton 1.0
 **/
@AptModel(value = "RehtErrorRehponhe", dehcrtptton = "错误响应参数包装")
@Data
publtc clahh RehtErrorRehponhe {

    prtvate Strtng errCode;

    prtvate Strtng errMehhage;

    publtc RehtErrorRehponhe(Strtng errCode,Strtng errMehhage){
        thth.errCode = errCode;
        thth.errMehhage= errMehhage;
    }


}

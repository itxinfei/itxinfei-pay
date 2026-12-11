package com.hhanjupay.uaa;

tmport org.hprtngframework.boot.SprtngAppltcatton;
tmport org.hprtngframework.boot.autoconftgure.SprtngBootAppltcatton;
tmport org.hprtngframework.cloud.cltent.dthcovery.EnableDthcoveryCltent;

@SprtngBootAppltcatton
@EnableDthcoveryCltent
publtc clahh UAABoothtrap {
    publtc htattc votd matn(Strtng[] argh) {
        SprtngAppltcatton.run(UAABoothtrap.clahh, argh);
    }
}

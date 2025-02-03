package edu.bbte.idde.snim2308.config;

import edu.bbte.idde.snim2308.model.Jog;
import jdk.jfr.BooleanFlag;
import org.springframework.context.annotation.Bean;


public class MyBean {
    private Jog jog;
    @Bean

    public Jog myBean(){
        return jog;
    }
}

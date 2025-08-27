package logGroup;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class Main {
    /*Declaramos nuestra variable Logger a utilizar*/
    private static final Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {

        /*Dependiendo de lo que pongamos en log4j2.xml , se mostrarán unos logs u otros*/
        logger.trace("Mensaje de nivel TRACE");
        logger.debug("Mensaje de nivel DEBUG");
        logger.info("Mensaje de nivel INFO");
        logger.warn("Mensaje de nivel WARN");
        logger.error("Mensaje de nivel ERROR");
        logger.fatal("Mensaje de nivel FATAL");

        try {
            int result = 10 / 0;
        } catch (Exception e) {
            logger.error("Error en la división: ", e);
        }
    }
}
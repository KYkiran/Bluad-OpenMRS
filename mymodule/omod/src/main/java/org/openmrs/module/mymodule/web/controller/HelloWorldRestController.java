package org.openmrs.module.mymodule.web.controller;

import org.openmrs.module.webservices.rest.web.v1_0.controller.MainResourceController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/rest/v1/yourmodule") // This part determines the URL
public class HelloWorldRestController extends MainResourceController {

    @RequestMapping(value = "/hello", method = RequestMethod.GET)
    @ResponseBody
    public Object getHello() {
        return "{\"message\": \"Hello World from MyModule!\"}";
    }
}
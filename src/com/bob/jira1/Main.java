package com.bob.jira1;

import com.bob.jira1.service.AtmService;
import com.bob.jira1.ui.AtmMenu;



public class Main {


    public static void main(String[] args) {
        AtmService service=new AtmService();
        new AtmMenu(service).start(1);







    }
}

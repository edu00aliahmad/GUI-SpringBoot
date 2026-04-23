package com.ovonover.GUI_SpringBoot;

import javafx.application.Application;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GuiSpringBootApplication {

	public static void main(String[] args) {
		Application.launch(JFXWindow.class, args);
	}

}

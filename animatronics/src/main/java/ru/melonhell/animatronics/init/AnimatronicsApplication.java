package ru.melonhell.animatronics.init;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import ru.spliterash.springspigot.annotations.DisableMongo;

@SpringBootApplication(scanBasePackages = {"ru.melonhell.animatronics"})
@DisableMongo
public class AnimatronicsApplication {
}

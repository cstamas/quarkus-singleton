package org.cstamas.reproducer.quarkus;

import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugins.annotations.Component;
import org.apache.maven.plugins.annotations.Mojo;
import org.cstamas.reproducer.quarkus.components.SharedComponent;

@Mojo(name = "runit")
public class RunItMojo extends AbstractMojo {
    @Component(hint = "shared")
    private SharedComponent sharedComponent;

    @Override
    public void execute() {
        sharedComponent.runit("mojo");
    }
}

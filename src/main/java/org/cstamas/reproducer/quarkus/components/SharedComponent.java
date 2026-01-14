package org.cstamas.reproducer.quarkus.components;

import org.apache.maven.AbstractMavenLifecycleParticipant;
import org.apache.maven.execution.MavenSession;

import javax.inject.Named;
import javax.inject.Singleton;

@Singleton
@Named("shared")
public class SharedComponent extends AbstractMavenLifecycleParticipant {
    public SharedComponent() {
        System.out.println("Created!");
    }

    @Override
    public void afterProjectsRead(MavenSession session) {
        runit("afterProjectsRead");
    }

    public void runit(String from) {
        System.out.println("Running from ..." + from);
    }
}

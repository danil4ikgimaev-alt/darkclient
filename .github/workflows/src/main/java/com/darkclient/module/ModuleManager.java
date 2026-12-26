package com.darkclient.module;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ModuleManager {

    private final List<Module> modules = new ArrayList<>();

    public void register(Module module) {
        modules.add(module);
    }

    public List<Module> getModules() {
        return List.copyOf(modules);
    }

    public List<Module> getModulesByCategory(Category category) {
        return modules.stream()
                .filter(module -> module.getCategory() == category)
                .toList();
    }

    public Optional<Module> getModule(String name) {
        return modules.stream()
                .filter(module -> module.getName()
                        .equalsIgnoreCase(name))
                .findFirst();
    }

    public void toggleModule(String name) {
        getModule(name).ifPresent(Module::toggle);
    }

    public void onTick() {
        for (Module module : modules) {
            if (module.isEnabled()) {
                module.onTick();
            }
        }
    }

    public void disableAll() {
        for (Module module : modules) {
            module.setEnabled(false);
        }
    }
}

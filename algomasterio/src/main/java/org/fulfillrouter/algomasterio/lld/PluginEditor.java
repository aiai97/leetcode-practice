package org.fulfillrouter.algomasterio.lld;

import java.util.ArrayList;
import java.util.List;

// Implement interface EditorPlugin with:
// - String execute(String text)
// - String name()
//
// Implement UpperPlugin, TrimPlugin, and ExclaimPlugin.
// Each class must implement EditorPlugin and report its own required name.
// PluginEditor is complete; do not modify it.

interface EditorPlugin{
    String execute(String text);
    String name();
}

class UpperPlugin implements EditorPlugin{
    @Override
    public String execute(String text) {
        return text.toUpperCase();
    }

    @Override
    public String name() {
        return "upper";
    }
}

class TrimPlugin implements EditorPlugin{
    @Override
    public String execute(String text) {
        return text.trim();
    }

    @Override
    public String name() {
        return "trim";
    }
}

class ExclaimPlugin implements EditorPlugin{
    @Override
    public String execute(String text) {
        return text + "!";
    }

    @Override
    public String name() {
        return "exclaim";
    }
}
public class PluginEditor {
    private final List<EditorPlugin> installed = new ArrayList<>();

    public PluginEditor() {
    }

    private EditorPlugin create(String name) {
        EditorPlugin[] available = {
                new UpperPlugin(), new TrimPlugin(), new ExclaimPlugin()
        };
        for (EditorPlugin plugin : available) {
            if (plugin.name().equals(name)) {
                return plugin;
            }
        }
        return null;
    }

    public boolean install(String name) {
        EditorPlugin plugin = create(name);
        if (plugin == null) {
            return false;
        }
        for (EditorPlugin p : installed) {
            if (p.name().equals(name)) {
                return false;
            }
        }
        installed.add(plugin);
        return true;
    }

    public String[] installed() {
        String[] out = new String[installed.size()];
        for (int i = 0; i < installed.size(); i++) {
            out[i] = installed.get(i).name();
        }
        return out;
    }

    public int pluginCount() {
        return installed.size();
    }

    public String run(String text) {
        String out = text;
        for (EditorPlugin p : installed) {
            out = p.execute(out);
        }
        return out;
    }
}
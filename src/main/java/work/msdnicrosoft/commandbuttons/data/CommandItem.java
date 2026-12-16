package work.msdnicrosoft.commandbuttons.data;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;

public class CommandItem {
    private String displayName;
    private final ArrayList<Text> raw;

    public CommandItem(String displayName, ArrayList<Text> raw) {
        this.displayName = displayName;
        this.raw = raw;
    }

    public String getDisplayName() {
        return this.displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public ArrayList<Text> getRaw() {
        return this.raw;
    }

    public void serialize(@NotNull JsonObject jsonObject) {
        jsonObject.addProperty("displayName", this.displayName);
        JsonArray raw = new JsonArray();
        this.raw.forEach(text -> raw.add(text.getText()));
        jsonObject.add("raw", raw);
    }
}

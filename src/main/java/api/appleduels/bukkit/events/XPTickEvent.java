package api.appleduels.bukkit.events;

import api.appleduels.bukkit.enums.XPBehavior;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.entity.ExperienceOrb;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

@Getter
@AllArgsConstructor
public class XPTickEvent extends Event {
    @Getter
    private static final HandlerList handlerList = new HandlerList();
    private final ExperienceOrb experienceOrb;
    @Setter
    private XPBehavior behavior;

    @Override
    public @NotNull HandlerList getHandlers() {
        return handlerList;
    }
}

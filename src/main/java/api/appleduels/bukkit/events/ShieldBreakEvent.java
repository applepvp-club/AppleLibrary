package api.appleduels.bukkit.events;

import api.appleduels.bukkit.enums.ShieldBehavior;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

@Getter
@AllArgsConstructor
public class ShieldBreakEvent extends Event {
    @Getter
    private static final HandlerList handlerList = new HandlerList();
    private final Player player;
    @Setter
    private ShieldBehavior behavior;

    @Override
    public @NotNull HandlerList getHandlers() {
        return handlerList;
    }
}

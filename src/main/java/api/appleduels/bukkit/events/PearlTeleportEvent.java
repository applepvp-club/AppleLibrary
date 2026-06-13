package api.appleduels.bukkit.events;

import api.appleduels.bukkit.enums.PearlBehavior;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;

@Getter
@AllArgsConstructor
public class PearlTeleportEvent extends Event {
    @Getter
    private static final HandlerList handlerList = new HandlerList();
    private final Player player;
    private final EnderPearl enderPearl;
    @Setter
    private PearlBehavior pearlBehavior;

    @Override
    public @NotNull HandlerList getHandlers() {
        return handlerList;
    }
}

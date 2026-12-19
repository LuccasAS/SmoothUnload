package io.github.luccasas.smoothunload.v1_8_9.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.labymod.api.Laby;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Mixin(World.class)
public abstract class MixinWorld {
    @Unique
    private static final String ADDON_NAMESPACE = "smoothunload";
    @Unique
    private final Set<Object> hashedElements = new HashSet<>();

    @WrapOperation(method = "updateEntities", at = @At(value = "INVOKE", target = "Ljava/util/List;removeAll(Ljava/util/Collection;)Z"), require = 0)
    private boolean removeAllWithHashLookup(List<?> list, Collection<?> elements, Operation<Boolean> removeAll) {
        if (shouldHash(elements)) {
            return removeAllHashed(list, elements, removeAll);
        }
        return removeAll.call(list, elements);
    }

    @Unique
    private boolean shouldHash(Collection<?> elements) {
        return !elements.isEmpty() && Laby.labyAPI().addonService().isEnabled(ADDON_NAMESPACE);
    }

    @Unique
    private boolean removeAllHashed(List<?> list, Collection<?> elements, Operation<Boolean> removeAll) {
        hashedElements.addAll(elements);
        try {
            return removeAll.call(list, hashedElements);
        } finally {
            hashedElements.clear();
        }
    }
}

package net.yiran.tmo.core.mixins;

import com.google.common.collect.Multimap;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.yiran.tmo.core.IMaterialMultiplier;
import org.spongepowered.asm.mixin.Mixin;
import se.mickelus.tetra.module.data.EffectData;
import se.mickelus.tetra.module.data.MaterialMultiplier;

@Mixin(MaterialMultiplier.class)
public class MaterialMultiplierMixin implements IMaterialMultiplier {
    public EffectData magicEffects;
    public Multimap<Holder<Attribute>, AttributeModifier> magicAttributes;

    @Override
    public Multimap<Holder<Attribute>, AttributeModifier> getMagicAttributes() {
        return magicAttributes;
    }

    @Override
    public EffectData getMagicEffects() {
        return magicEffects;
    }
}

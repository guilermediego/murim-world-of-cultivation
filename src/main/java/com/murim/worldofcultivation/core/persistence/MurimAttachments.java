package com.murim.worldofcultivation.core.persistence;

import com.murim.worldofcultivation.MurimMod;
import com.murim.worldofcultivation.reincarnation.BodyData;
import com.murim.worldofcultivation.reincarnation.SoulData;
import net.neoforged.neoforge.attachment.AttachmentType;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class MurimAttachments {
    public static final DeferredRegister<AttachmentType<?>> ATTACHMENT_TYPES =
            DeferredRegister.create(NeoForgeRegistries.ATTACHMENT_TYPES, MurimMod.MOD_ID);

    public static final Supplier<AttachmentType<SoulData>> SOUL_DATA = ATTACHMENT_TYPES.register(
            "soul_data", () -> AttachmentType.builder(SoulData::new).copyOnDeath().build()
    );

    public static final Supplier<AttachmentType<BodyData>> BODY_DATA = ATTACHMENT_TYPES.register(
            "body_data", () -> AttachmentType.builder(BodyData::new).copyOnDeath().build()
    );
}

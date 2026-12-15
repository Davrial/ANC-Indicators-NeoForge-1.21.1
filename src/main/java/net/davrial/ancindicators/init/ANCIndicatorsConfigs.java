package net.davrial.ancindicators.init;

import net.davrial.ancindicators.ANCIndicators;
import net.neoforged.fml.event.lifecycle.FMLConstructModEvent;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.ModList;
import net.neoforged.bus.api.SubscribeEvent;

import net.davrial.ancindicators.configuration.AdditionalColorsConfigConfiguration;
import net.davrial.ancindicators.ANCIndicators;

@EventBusSubscriber(modid = ANCIndicators.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class ANCIndicatorsConfigs {
	@SubscribeEvent
	public static void register(FMLConstructModEvent event) {
		event.enqueueWork(() -> {
			ModList.get().getModContainerById("ancindicators").get().registerConfig(ModConfig.Type.COMMON, AdditionalColorsConfigConfiguration.SPEC, "ancindicators-additionalcolors.toml");
		});
	}
}

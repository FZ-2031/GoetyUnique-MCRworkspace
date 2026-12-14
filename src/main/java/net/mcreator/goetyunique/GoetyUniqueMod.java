package net.mcreator.goetyunique;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;

import net.minecraftforge.network.simple.SimpleChannel;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.NetworkEvent;
import net.minecraftforge.fml.util.thread.SidedThreadGroups;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.common.MinecraftForge;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.network.FriendlyByteBuf;

import net.mcreator.goetyunique.init.GoetyUniqueModTabs;
import net.mcreator.goetyunique.init.GoetyUniqueModSounds;
import net.mcreator.goetyunique.init.GoetyUniqueModParticleTypes;
import net.mcreator.goetyunique.init.GoetyUniqueModMobEffects;
import net.mcreator.goetyunique.init.GoetyUniqueModMenus;
import net.mcreator.goetyunique.init.GoetyUniqueModItems;
import net.mcreator.goetyunique.init.GoetyUniqueModEntities;
import net.mcreator.goetyunique.init.GoetyUniqueModEnchantments;
import net.mcreator.goetyunique.init.GoetyUniqueModBlocks;
import net.mcreator.goetyunique.init.GoetyUniqueModBlockEntities;

import java.util.function.Supplier;
import java.util.function.Function;
import java.util.function.BiConsumer;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.List;
import java.util.Collection;
import java.util.ArrayList;
import java.util.AbstractMap;

@Mod("goety_unique")
public class GoetyUniqueMod {
	public static final Logger LOGGER = LogManager.getLogger(GoetyUniqueMod.class);
	public static final String MODID = "goety_unique";

	public GoetyUniqueMod(FMLJavaModLoadingContext context) {
		// Start of user code block mod constructor
		// End of user code block mod constructor
		MinecraftForge.EVENT_BUS.register(this);
		IEventBus bus = context.getModEventBus();
		GoetyUniqueModSounds.REGISTRY.register(bus);
		GoetyUniqueModBlocks.REGISTRY.register(bus);
		GoetyUniqueModBlockEntities.REGISTRY.register(bus);
		GoetyUniqueModItems.REGISTRY.register(bus);
		GoetyUniqueModEntities.REGISTRY.register(bus);
		GoetyUniqueModEnchantments.REGISTRY.register(bus);
		GoetyUniqueModTabs.REGISTRY.register(bus);

		GoetyUniqueModMobEffects.REGISTRY.register(bus);

		GoetyUniqueModParticleTypes.REGISTRY.register(bus);

		GoetyUniqueModMenus.REGISTRY.register(bus);

		// Start of user code block mod init
		// End of user code block mod init
	}

	// Start of user code block mod methods
	// End of user code block mod methods
	private static final String PROTOCOL_VERSION = "1";
	public static final SimpleChannel PACKET_HANDLER = NetworkRegistry.newSimpleChannel(ResourceLocation.fromNamespaceAndPath(MODID, MODID), () -> PROTOCOL_VERSION, PROTOCOL_VERSION::equals, PROTOCOL_VERSION::equals);
	private static int messageID = 0;

	public static <T> void addNetworkMessage(Class<T> messageType, BiConsumer<T, FriendlyByteBuf> encoder, Function<FriendlyByteBuf, T> decoder, BiConsumer<T, Supplier<NetworkEvent.Context>> messageConsumer) {
		PACKET_HANDLER.registerMessage(messageID, messageType, encoder, decoder, messageConsumer);
		messageID++;
	}

	private static final Collection<AbstractMap.SimpleEntry<Runnable, Integer>> workQueue = new ConcurrentLinkedQueue<>();

	public static void queueServerWork(int tick, Runnable action) {
		if (Thread.currentThread().getThreadGroup() == SidedThreadGroups.SERVER)
			workQueue.add(new AbstractMap.SimpleEntry<>(action, tick));
	}

	@SubscribeEvent
	public void tick(TickEvent.ServerTickEvent event) {
		if (event.phase == TickEvent.Phase.END) {
			List<AbstractMap.SimpleEntry<Runnable, Integer>> actions = new ArrayList<>();
			workQueue.forEach(work -> {
				work.setValue(work.getValue() - 1);
				if (work.getValue() == 0)
					actions.add(work);
			});
			actions.forEach(e -> e.getKey().run());
			workQueue.removeAll(actions);
		}
	}
}
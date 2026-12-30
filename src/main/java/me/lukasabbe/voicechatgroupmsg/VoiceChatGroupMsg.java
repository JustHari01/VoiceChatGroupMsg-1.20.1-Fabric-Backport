package me.lukasabbe.voicechatgroupmsg;

import de.maxhenkel.voicechat.api.Group;
import de.maxhenkel.voicechat.api.VoicechatPlugin;
import de.maxhenkel.voicechat.api.VoicechatServerApi;
import de.maxhenkel.voicechat.api.events.EventRegistration;
import de.maxhenkel.voicechat.api.events.VoicechatServerStartedEvent;
import net.fabricmc.api.DedicatedServerModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.network.ServerPlayerEntity;



import java.util.UUID;

public class VoiceChatGroupMsg implements DedicatedServerModInitializer, VoicechatPlugin {
    public final static String MOD_ID = "voicechatgroupmsg";
    private static volatile VoicechatServerApi API = null;
    @Override
    public void onInitializeServer() {
        CommandRegistrationCallback.EVENT.register(Commands::CreateGroupMsgCommand);
    }

    @Override
    public String getPluginId() {
        return MOD_ID;
    }

    @Override
    public void registerEvents(EventRegistration registration) {
        registration.registerEvent(VoicechatServerStartedEvent.class, this::onServerStarted);
    }

    public void onServerStarted(VoicechatServerStartedEvent event) {
        API = event.getVoicechat();
    }

    public static Group getPlayerGroup(ServerPlayerEntity player) {
        var api = API;
        if (api == null || player == null) return null;
        var connection = api.getConnectionOf(player.getUuid());
        return connection != null && connection.isInGroup() ? connection.getGroup() : null;
    }

    public static boolean isPlayerInGroup(ServerPlayerEntity player, UUID id) {
        var current = getPlayerGroup(player);
        return current != null && id.equals(current.getId());
    }
}

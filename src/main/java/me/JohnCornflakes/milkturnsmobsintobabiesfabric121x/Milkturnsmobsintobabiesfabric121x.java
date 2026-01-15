package me.JohnCornflakes.milkturnsmobsintobabiesfabric121x;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.entity.mob.*;
import net.minecraft.entity.passive.DolphinEntity;
import net.minecraft.entity.passive.ParrotEntity;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Milkturnsmobsintobabiesfabric121x implements ModInitializer {
    public static final String MOD_ID = "milkturnsmobsintobabiesfabric121x";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    public static ModConfig CONFIG;

    @Override
    public void onInitialize() {
        SoundEvent milkFail = SoundEvents.BLOCK_CRAFTER_FAIL;
        SoundEvent milkSuccess = SoundEvents.ENTITY_ILLUSIONER_CAST_SPELL;
        float failVolume = 15.0f;

        CONFIG = ModConfig.load();

        AttackEntityCallback.EVENT.register((player, world, hand, entity, entityHitResult) -> {
//            LOGGER.info(world.toString());
//            LOGGER.info(hand.toString());
            //CHECK IF THERE IS DOLPHIN FUNCTIONALITY 1.21.2+

            if (!world.isClient()) {
                ItemStack itemInHand = player.getMainHandStack();
                if (itemInHand.getItem() == Items.MILK_BUCKET) {
                    if (entity instanceof PassiveEntity) {
                        if (entity instanceof ParrotEntity) {
                            world.playSound(null, entity.getBlockPos(), milkFail, SoundCategory.BLOCKS, failVolume, 1.0f);
                            return ActionResult.FAIL;
                        } else if (entity instanceof VillagerEntity && !CONFIG.worksOnVillagers) {
                            world.playSound(null, entity.getBlockPos(), milkFail, SoundCategory.BLOCKS, failVolume, 1.0f);
                            return ActionResult.FAIL;
                        }

//                        ((PassiveEntity) entity).setBaby(true);
                        PassiveEntity passiveEntity = (PassiveEntity) entity;
                        if (passiveEntity.isBaby()) {
                            world.playSound(null, entity.getBlockPos(), milkFail, SoundCategory.BLOCKS, failVolume, 1.0f);
                        } else {
                            if (!player.isCreative()) {
                                ItemStack bucket = new ItemStack(Items.BUCKET);
                                player.setStackInHand(player.preferredHand, bucket);
//                            world.playSoundFromEntity(player,entity, SoundEvents.BLOCK_ENCHANTMENT_TABLE_USE, SoundCategory.BLOCKS, 10.0f, 1.0f);
                            }
                            passiveEntity.setBaby(true);
                            world.playSound(null, entity.getBlockPos(), milkSuccess, SoundCategory.BLOCKS, 10.0f, 1.0f);
                        }

                        return ActionResult.FAIL;
                    } else if (entity instanceof ZombieEntity || entity instanceof DrownedEntity || entity instanceof HuskEntity || entity instanceof ZombieVillagerEntity) {
                        if (CONFIG.worksOnHostiles) {
                            ZombieEntity zombieEntity = (ZombieEntity) entity;
                            if (zombieEntity.isBaby()) {
                                world.playSound(null, entity.getBlockPos(), milkFail, SoundCategory.BLOCKS, failVolume, 1.0f);
                                return ActionResult.PASS; //I'm putting this here because I don't want people being unable to fight mobs just because they're holding milk
                            } else {
                                if (!player.isCreative()) {
                                    ItemStack bucket = new ItemStack(Items.BUCKET);
                                    player.setStackInHand(player.preferredHand, bucket);
                                }
                                zombieEntity.setBaby(true);
                                world.playSound(null, entity.getBlockPos(), milkSuccess, SoundCategory.BLOCKS, 10.0f, 1.0f);
                            }
                        } else {
                            return ActionResult.PASS;
                        }



                        return ActionResult.FAIL;
                    } else if (entity instanceof PiglinEntity) {
                        if (CONFIG.worksOnPiglins) {
                            PiglinEntity piglinEntity = (PiglinEntity) entity;
                            if (piglinEntity.isBaby()) {
                                world.playSound(null, entity.getBlockPos(), milkFail, SoundCategory.BLOCKS, failVolume, 1.0f);
                                return ActionResult.PASS;
                            } else {
                                if (!player.isCreative()) {
                                    ItemStack bucket = new ItemStack(Items.BUCKET);
                                    player.setStackInHand(player.preferredHand, bucket);
                                }
                                piglinEntity.setBaby(true);
                                world.playSound(null, entity.getBlockPos(), milkSuccess, SoundCategory.BLOCKS, 10.0f, 1.0f);
                                return ActionResult.FAIL;
                            }
                        } else {
                            world.playSound(null, entity.getBlockPos(), milkFail, SoundCategory.BLOCKS, failVolume, 1.0f);
                            return ActionResult.PASS;
                        }


                    } else if (!(entity instanceof HostileEntity)) {
                        world.playSound(null, entity.getBlockPos(), milkFail, SoundCategory.BLOCKS, failVolume, 1.0f);
                        return ActionResult.FAIL;
                    }
                }
            }

            return ActionResult.PASS;
        });
    }
}

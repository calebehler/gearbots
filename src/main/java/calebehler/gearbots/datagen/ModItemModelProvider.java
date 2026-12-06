package calebehler.gearbots.datagen;

import calebehler.gearbots.CreateGearbots;
import calebehler.gearbots.item.custom.ModItems;
import com.simibubi.create.Create;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;

public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, CreateGearbots.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        withExistingParent(ModItems.GEARBOT_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
    }

    private ItemModelBuilder handheldItem(DeferredItem<?> item) {
        return withExistingParent(item.getId().getPath(),
            ResourceLocation.parse("item/handheld")).texture("layer0",
            ResourceLocation.fromNamespaceAndPath(CreateGearbots.MODID, "item/" + item.getId().getPath()));
    }
}

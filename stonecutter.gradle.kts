plugins {
    id("dev.kikugie.stonecutter")
    id("net.fabricmc.fabric-loom-remap") version "1.19-SNAPSHOT" apply false
}

stonecutter active "26.4"

// See https://stonecutter.kikugie.dev/wiki/config/params
stonecutter parameters {
    swaps["mod_version"] = "\"${property("mod.version")}\";"
    swaps["minecraft"] = "\"${node.metadata.version}\";"
    constants["release"] = property("mod.id") != "template"
    targets["fapi"] = node.project.property("deps.fabric_api") as String

    replacements {
        string(current.parsed >= "1.21.11") {
            replace("ResourceLocation", "Identifier")
        }
        string(current.parsed >= "26.1", "gui_graphics_replacements") {
            // These replacements apply only to LabelAndItemController
            replace("GuiGraphics", "GuiGraphicsExtractor")
            replace("render", "extractRenderState")
            replace("graphics.drawString", "graphics.text")
            replace("renderFakeItem", "fakeItem")
        }
        string(current.parsed >= "26.3") {
            replace("createLookup", "createWorldLookup")
        }
    }
}

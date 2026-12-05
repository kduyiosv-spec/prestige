package dev.zprestige.prestige.client.shader;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.zprestige.prestige.api.mixin.IShaderProgram;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Defines;
import net.minecraft.client.gl.GlUniform;
import net.minecraft.client.gl.ShaderProgram;
import net.minecraft.client.gl.ShaderProgramKey;
import net.minecraft.client.render.VertexFormat;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

//#SKIDDED
public class GlProgram {
    private static final List<GlProgram> REGISTERED_PROGRAMS = new ArrayList<>();
    private final ShaderProgramKey key;

    public ShaderProgram backingProgram;

    public GlProgram(Identifier id, VertexFormat vertexFormat) {
        this.key = new ShaderProgramKey(id, vertexFormat, Defines.EMPTY);
        REGISTERED_PROGRAMS.add(this);
    }

    public ShaderProgram getProgram() {
        if (backingProgram == null) {
            backingProgram = MinecraftClient.getInstance().getShaderLoader().getOrCreateProgram(key);
            setup();
        }
        return backingProgram;
    }

    public void use() {
        RenderSystem.setShader(getProgram());
    }

    protected void setup() {}

    protected GlUniform findUniform(String name) {
        return (GlUniform) ((IShaderProgram) getProgram()).getUniformsHook().get(name);
    }

    public static void forEachProgram(java.util.function.Consumer<GlProgram> loader) {
        REGISTERED_PROGRAMS.forEach(loader);
    }
}

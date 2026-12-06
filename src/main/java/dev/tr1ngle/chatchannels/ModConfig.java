package dev.tr1ngle.chatchannels;

import org.lwjgl.sdl.SDL;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import org.lwjgl.sdl.SDLKeycode;
import org.lwjgl.sdl.SDL_KeyboardEvent;

@Config(name = "chat-channels")
public class ModConfig implements ConfigData
{
	public Keybind switchChannelKey = Keybind.LeftAlt;
	public boolean showHelpText = true;
	
	public static enum Keybind
	{
		LeftAlt("Left Alt", SDLKeycode.SDL_KMOD_LALT),
		RightAlt("Right Alt", SDLKeycode.SDL_KMOD_RALT),
		LeftCtrl("Left Ctrl", SDLKeycode.SDL_KMOD_LCTRL),
		RightCtrl("Right Ctrl", SDLKeycode.SDL_KMOD_RCTRL),
		RightShift("Right Shift", SDLKeycode.SDL_KMOD_RSHIFT),
		;

		private final String name;
		private final int keyCode;

		Keybind(String name, int keyCode)
		{
			this.name = name;
			this.keyCode = keyCode;
		}

		public String asString()
		{
			return name;
		}

		public int getKeyCode()
		{
			return keyCode;
		}
	}
}

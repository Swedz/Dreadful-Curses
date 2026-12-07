package net.swedz.dreadful_curses.text;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Style;

public final class DreadfulStyles
{
	public static Style SUBTEXT = Style.EMPTY.applyFormats(ChatFormatting.GRAY, ChatFormatting.ITALIC);
	
	public static Style GEAS_HEADER     = Style.EMPTY.applyFormats(ChatFormatting.GOLD);
	public static Style GEAS_SUPERSEDES = Style.EMPTY.applyFormats(ChatFormatting.RED, ChatFormatting.ITALIC);
	
	public static Style KEYWORD    = Style.EMPTY.applyFormats(ChatFormatting.DARK_GRAY, ChatFormatting.ITALIC);
	public static Style DEBUG_INFO = Style.EMPTY.applyFormats(ChatFormatting.GRAY);
	
	public static Style BOOK_ENTRY_TITLE_VAMPIRIC = Style.EMPTY.applyFormats(ChatFormatting.RED);
	public static Style BOOK_ENTRY_TITLE_LUNAR    = Style.EMPTY.applyFormats(ChatFormatting.AQUA);
	public static Style BOOK_ENTRY_TITLE_GOOD     = Style.EMPTY.applyFormats(ChatFormatting.YELLOW);
}

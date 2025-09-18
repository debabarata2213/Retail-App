package com.backbase.modelbank.retailbankingapp.journey.digitalinvestingtrading

import android.content.ComponentName
import android.content.Intent
import android.view.KeyEvent
import android.view.Menu
import android.view.MenuItem
import android.view.SubMenu
import org.robolectric.fakes.RoboMenuItem
import org.robolectric.fakes.RoboSubMenu

internal class TestMenu: Menu {

    private val menus: MutableList<MenuItem?> = mutableListOf()
    private val subMenus: MutableList<SubMenu?> = mutableListOf()

    override fun add(p0: CharSequence?): MenuItem {
        return RoboMenuItem().apply {
            setTitle(p0)
            menus.add(this)
        }
    }

    override fun add(p0: Int): MenuItem {
        return RoboMenuItem().apply {
            setTitle(p0)
            menus.add(this)
        }
    }

    override fun add(p0: Int, p1: Int, p2: Int, p3: CharSequence?): MenuItem {
        return add(p3)
    }

    override fun add(p0: Int, p1: Int, p2: Int, p3: Int): MenuItem {
        return add(p0)
    }

    override fun addSubMenu(p0: CharSequence?): SubMenu {
        return RoboSubMenu().apply {
            setHeaderTitle(p0)
            subMenus.add(this)
        }
    }

    override fun addSubMenu(p0: Int): SubMenu {
        return RoboSubMenu().apply {
            setHeaderTitle(p0)
            subMenus.add(this)
        }
    }

    override fun addSubMenu(p0: Int, p1: Int, p2: Int, p3: CharSequence?): SubMenu {
        return addSubMenu(p0)
    }

    override fun addSubMenu(p0: Int, p1: Int, p2: Int, p3: Int): SubMenu {
        return addSubMenu(p0)
    }

    override fun addIntentOptions(
        p0: Int,
        p1: Int,
        p2: Int,
        p3: ComponentName?,
        p4: Array<out Intent>?,
        p5: Intent?,
        p6: Int,
        p7: Array<out MenuItem>?
    ): Int {
        return -1
    }

    override fun removeItem(p0: Int) {
        menus.removeIf { it?.itemId == p0 }
    }

    override fun removeGroup(p0: Int) {
        menus.removeIf { it?.groupId == p0 }
    }

    override fun clear() {
        menus.clear()
        subMenus.clear()
    }

    override fun setGroupCheckable(p0: Int, p1: Boolean, p2: Boolean) {}

    override fun setGroupVisible(p0: Int, p1: Boolean) {}

    override fun setGroupEnabled(p0: Int, p1: Boolean) {}

    override fun hasVisibleItems(): Boolean {
        return false
    }

    override fun findItem(p0: Int): MenuItem? {
        return menus.find { it?.itemId == p0 }
    }

    override fun size(): Int {
        return menus.size
    }

    override fun getItem(p0: Int): MenuItem? {
        return menus[p0]
    }

    override fun close() {
        menus.clear()
        subMenus.clear()
    }

    override fun performShortcut(p0: Int, p1: KeyEvent?, p2: Int): Boolean {
        return false
    }

    override fun isShortcutKey(p0: Int, p1: KeyEvent?): Boolean {
        return false
    }

    override fun performIdentifierAction(p0: Int, p1: Int): Boolean {
        return false
    }

    override fun setQwertyMode(p0: Boolean) {}
}
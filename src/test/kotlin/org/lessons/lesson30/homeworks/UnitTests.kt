package org.lessons.lesson30.homeworks


import lesson30.homeworks.InventoryManager
import org.junit.jupiter.api.Assertions.assertEquals
import kotlin.test.Test


class InventoryManagerTest {

    @Test
    fun getItemCountSingleItem() {
        val invManager = InventoryManager(70)
        invManager.addItem("pen", 10)
        assertEquals(10, invManager.getItemCount("pen"), "10: Inventory name is pen")
    }

    @Test
    fun getItemCountTwoItems() {
        val invManager = InventoryManager(70)
        invManager.addItem("pen", 10)
        invManager.addItem("pencil", 20)
        assertEquals(10, invManager.getItemCount("pen"), "10: Inventory name is pen")
        assertEquals(20, invManager.getItemCount("pencil"), "10: Inventory name is pencil")
    }

    @Test
    fun getItemCountEmptyInv() {
        val invManager = InventoryManager(70)
        assertEquals(0, invManager.getItemCount("pen"), "0: Inventory name is not found")
    }

    @Test
    fun getItemCountNoItemExists() {
        val invManager = InventoryManager(70)
        invManager.addItem("pen", 10)
        assertEquals(0, invManager.getItemCount("notebook"), "0: No such inventory name")
    }

    @Test
    fun getItemCountEmptyInvName() {
        val invManager = InventoryManager(70)
        invManager.addItem("pen", 10)
        assertEquals(0, invManager.getItemCount(""), "0: Inventory name is empty string")
    }

    @Test
    fun getItemJustAdded() {
        val invManager = InventoryManager(70)
        invManager.addItem("pen", 10)
        invManager.addItem("pen", 10)
        assertEquals(20, invManager.getItemCount("pen"), "20: Inventory name is pen")
    }

    @Test
    fun getItemJustRemoved() {
        val invManager = InventoryManager(70)
        invManager.addItem("pen", 10)
        invManager.removeItem("pen", 4)
        assertEquals(6, invManager.getItemCount("pen"), "6: Inventory name is pen")
    }

    @Test
    fun addItemIncrease(){
        val invManager = InventoryManager(70)
        invManager.addItem("pen", 10)
        invManager.addItem("pen", 20)
        assertEquals(30, invManager.getItemCount("pen"), "30: Increased number of pen inventory")
    }

    @Test
    fun addItemDecrease(){
        val invManager = InventoryManager(70)
        invManager.addItem("pen", 10)
        invManager.addItem("pen", -2)
        assertEquals(8, invManager.getItemCount("pen"), "8: Increased number of pen inventory")
    }

    @Test
    fun removeItemSingle(){
        val invManager = InventoryManager(70)
        invManager.addItem("pen", 10)
        invManager.removeItem("pen", 2)
        assertEquals(8, invManager.getItemCount("pen"), "8: Decreased number of pen inventory")
    }

    @Test
    fun removeItemAll(){
        val invManager = InventoryManager(70)
        invManager.addItem("pen", 10)
        invManager.removeItem("pen", 10)
        assertEquals(0, invManager.getItemCount("pen"), "0: No pen inventory")
    }

    @Test
    fun removeItemNotExist(){
        val invManager = InventoryManager(70)
        invManager.addItem("pen", 10)
        invManager.removeItem("pencil", 2)
        assertEquals(0, invManager.getItemCount("pencil"), "0: No pencil inventory")
    }


}


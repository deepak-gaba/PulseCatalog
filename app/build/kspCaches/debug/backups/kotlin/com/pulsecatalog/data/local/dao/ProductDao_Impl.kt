package com.pulsecatalog.`data`.local.dao

import androidx.room.EntityDeleteOrUpdateAdapter
import androidx.room.EntityInsertAdapter
import androidx.room.EntityUpsertAdapter
import androidx.room.RoomDatabase
import androidx.room.coroutines.createFlow
import androidx.room.util.appendPlaceholders
import androidx.room.util.getColumnIndexOrThrow
import androidx.room.util.getTotalChangedRows
import androidx.room.util.performInTransactionSuspending
import androidx.room.util.performSuspending
import androidx.sqlite.SQLiteStatement
import com.pulsecatalog.`data`.local.Converters
import com.pulsecatalog.`data`.local.entity.LocalRestock
import com.pulsecatalog.`data`.local.entity.ProductEntity
import javax.`annotation`.processing.Generated
import kotlin.Double
import kotlin.Int
import kotlin.Long
import kotlin.String
import kotlin.Suppress
import kotlin.Unit
import kotlin.collections.List
import kotlin.collections.MutableList
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass
import kotlin.text.StringBuilder
import kotlinx.coroutines.flow.Flow

@Generated(value = ["androidx.room.RoomProcessor"])
@Suppress(names = ["UNCHECKED_CAST", "DEPRECATION", "REDUNDANT_PROJECTION", "REMOVAL"])
public class ProductDao_Impl(
  __db: RoomDatabase,
) : ProductDao() {
  private val __db: RoomDatabase

  private val __upsertAdapterOfProductEntity: EntityUpsertAdapter<ProductEntity>

  private val __converters: Converters = Converters()
  init {
    this.__db = __db
    this.__upsertAdapterOfProductEntity = EntityUpsertAdapter<ProductEntity>(object :
        EntityInsertAdapter<ProductEntity>() {
      protected override fun createQuery(): String =
          "INSERT INTO `products` (`id`,`title`,`description`,`category`,`brand`,`price`,`discountPercentage`,`rating`,`stock`,`availabilityStatus`,`thumbnail`,`images`,`cachedAtMillis`,`restockedUnits`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

      protected override fun bind(statement: SQLiteStatement, entity: ProductEntity) {
        statement.bindLong(1, entity.id.toLong())
        statement.bindText(2, entity.title)
        statement.bindText(3, entity.description)
        statement.bindText(4, entity.category)
        val _tmpBrand: String? = entity.brand
        if (_tmpBrand == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpBrand)
        }
        statement.bindDouble(6, entity.price)
        statement.bindDouble(7, entity.discountPercentage)
        statement.bindDouble(8, entity.rating)
        statement.bindLong(9, entity.stock.toLong())
        val _tmpAvailabilityStatus: String? = entity.availabilityStatus
        if (_tmpAvailabilityStatus == null) {
          statement.bindNull(10)
        } else {
          statement.bindText(10, _tmpAvailabilityStatus)
        }
        statement.bindText(11, entity.thumbnail)
        val _tmp: String = __converters.fromStringList(entity.images)
        statement.bindText(12, _tmp)
        statement.bindLong(13, entity.cachedAtMillis)
        statement.bindLong(14, entity.restockedUnits.toLong())
      }
    }, object : EntityDeleteOrUpdateAdapter<ProductEntity>() {
      protected override fun createQuery(): String =
          "UPDATE `products` SET `id` = ?,`title` = ?,`description` = ?,`category` = ?,`brand` = ?,`price` = ?,`discountPercentage` = ?,`rating` = ?,`stock` = ?,`availabilityStatus` = ?,`thumbnail` = ?,`images` = ?,`cachedAtMillis` = ?,`restockedUnits` = ? WHERE `id` = ?"

      protected override fun bind(statement: SQLiteStatement, entity: ProductEntity) {
        statement.bindLong(1, entity.id.toLong())
        statement.bindText(2, entity.title)
        statement.bindText(3, entity.description)
        statement.bindText(4, entity.category)
        val _tmpBrand: String? = entity.brand
        if (_tmpBrand == null) {
          statement.bindNull(5)
        } else {
          statement.bindText(5, _tmpBrand)
        }
        statement.bindDouble(6, entity.price)
        statement.bindDouble(7, entity.discountPercentage)
        statement.bindDouble(8, entity.rating)
        statement.bindLong(9, entity.stock.toLong())
        val _tmpAvailabilityStatus: String? = entity.availabilityStatus
        if (_tmpAvailabilityStatus == null) {
          statement.bindNull(10)
        } else {
          statement.bindText(10, _tmpAvailabilityStatus)
        }
        statement.bindText(11, entity.thumbnail)
        val _tmp: String = __converters.fromStringList(entity.images)
        statement.bindText(12, _tmp)
        statement.bindLong(13, entity.cachedAtMillis)
        statement.bindLong(14, entity.restockedUnits.toLong())
        statement.bindLong(15, entity.id.toLong())
      }
    })
  }

  public override suspend fun upsertFromRemote(products: List<ProductEntity>): Unit =
      performInTransactionSuspending(__db) {
    super@ProductDao_Impl.upsertFromRemote(products)
  }

  public override suspend fun restock(id: Int, units: Int): Int? =
      performInTransactionSuspending(__db) {
    super@ProductDao_Impl.restock(id, units)
  }

  protected override suspend fun upsert(products: List<ProductEntity>): Unit =
      performSuspending(__db, false, true) { _connection ->
    __upsertAdapterOfProductEntity.upsert(_connection, products)
  }

  public override fun observe(query: String, category: String?): Flow<List<ProductEntity>> {
    val _sql: String = """
        |
        |        SELECT * FROM products
        |        WHERE (? = '' OR title LIKE '%' || ? || '%' OR brand LIKE '%' || ? || '%'
        |               OR category LIKE '%' || ? || '%' OR description LIKE '%' || ? || '%')
        |          AND (? IS NULL OR category = ?)
        |        ORDER BY id
        |        
        """.trimMargin()
    return createFlow(__db, false, arrayOf("products")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindText(_argIndex, query)
        _argIndex = 2
        _stmt.bindText(_argIndex, query)
        _argIndex = 3
        _stmt.bindText(_argIndex, query)
        _argIndex = 4
        _stmt.bindText(_argIndex, query)
        _argIndex = 5
        _stmt.bindText(_argIndex, query)
        _argIndex = 6
        if (category == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, category)
        }
        _argIndex = 7
        if (category == null) {
          _stmt.bindNull(_argIndex)
        } else {
          _stmt.bindText(_argIndex, category)
        }
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfBrand: Int = getColumnIndexOrThrow(_stmt, "brand")
        val _columnIndexOfPrice: Int = getColumnIndexOrThrow(_stmt, "price")
        val _columnIndexOfDiscountPercentage: Int = getColumnIndexOrThrow(_stmt,
            "discountPercentage")
        val _columnIndexOfRating: Int = getColumnIndexOrThrow(_stmt, "rating")
        val _columnIndexOfStock: Int = getColumnIndexOrThrow(_stmt, "stock")
        val _columnIndexOfAvailabilityStatus: Int = getColumnIndexOrThrow(_stmt,
            "availabilityStatus")
        val _columnIndexOfThumbnail: Int = getColumnIndexOrThrow(_stmt, "thumbnail")
        val _columnIndexOfImages: Int = getColumnIndexOrThrow(_stmt, "images")
        val _columnIndexOfCachedAtMillis: Int = getColumnIndexOrThrow(_stmt, "cachedAtMillis")
        val _columnIndexOfRestockedUnits: Int = getColumnIndexOrThrow(_stmt, "restockedUnits")
        val _result: MutableList<ProductEntity> = mutableListOf()
        while (_stmt.step()) {
          val _item: ProductEntity
          val _tmpId: Int
          _tmpId = _stmt.getLong(_columnIndexOfId).toInt()
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpDescription: String
          _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          val _tmpCategory: String
          _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          val _tmpBrand: String?
          if (_stmt.isNull(_columnIndexOfBrand)) {
            _tmpBrand = null
          } else {
            _tmpBrand = _stmt.getText(_columnIndexOfBrand)
          }
          val _tmpPrice: Double
          _tmpPrice = _stmt.getDouble(_columnIndexOfPrice)
          val _tmpDiscountPercentage: Double
          _tmpDiscountPercentage = _stmt.getDouble(_columnIndexOfDiscountPercentage)
          val _tmpRating: Double
          _tmpRating = _stmt.getDouble(_columnIndexOfRating)
          val _tmpStock: Int
          _tmpStock = _stmt.getLong(_columnIndexOfStock).toInt()
          val _tmpAvailabilityStatus: String?
          if (_stmt.isNull(_columnIndexOfAvailabilityStatus)) {
            _tmpAvailabilityStatus = null
          } else {
            _tmpAvailabilityStatus = _stmt.getText(_columnIndexOfAvailabilityStatus)
          }
          val _tmpThumbnail: String
          _tmpThumbnail = _stmt.getText(_columnIndexOfThumbnail)
          val _tmpImages: List<String>
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfImages)
          _tmpImages = __converters.toStringList(_tmp)
          val _tmpCachedAtMillis: Long
          _tmpCachedAtMillis = _stmt.getLong(_columnIndexOfCachedAtMillis)
          val _tmpRestockedUnits: Int
          _tmpRestockedUnits = _stmt.getLong(_columnIndexOfRestockedUnits).toInt()
          _item =
              ProductEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpBrand,_tmpPrice,_tmpDiscountPercentage,_tmpRating,_tmpStock,_tmpAvailabilityStatus,_tmpThumbnail,_tmpImages,_tmpCachedAtMillis,_tmpRestockedUnits)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun observeCategories(): Flow<List<String>> {
    val _sql: String = "SELECT DISTINCT category FROM products ORDER BY category"
    return createFlow(__db, false, arrayOf("products")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: MutableList<String> = mutableListOf()
        while (_stmt.step()) {
          val _item: String
          _item = _stmt.getText(0)
          _result.add(_item)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun observeById(id: Int): Flow<ProductEntity?> {
    val _sql: String = "SELECT * FROM products WHERE id = ?"
    return createFlow(__db, false, arrayOf("products")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id.toLong())
        val _columnIndexOfId: Int = getColumnIndexOrThrow(_stmt, "id")
        val _columnIndexOfTitle: Int = getColumnIndexOrThrow(_stmt, "title")
        val _columnIndexOfDescription: Int = getColumnIndexOrThrow(_stmt, "description")
        val _columnIndexOfCategory: Int = getColumnIndexOrThrow(_stmt, "category")
        val _columnIndexOfBrand: Int = getColumnIndexOrThrow(_stmt, "brand")
        val _columnIndexOfPrice: Int = getColumnIndexOrThrow(_stmt, "price")
        val _columnIndexOfDiscountPercentage: Int = getColumnIndexOrThrow(_stmt,
            "discountPercentage")
        val _columnIndexOfRating: Int = getColumnIndexOrThrow(_stmt, "rating")
        val _columnIndexOfStock: Int = getColumnIndexOrThrow(_stmt, "stock")
        val _columnIndexOfAvailabilityStatus: Int = getColumnIndexOrThrow(_stmt,
            "availabilityStatus")
        val _columnIndexOfThumbnail: Int = getColumnIndexOrThrow(_stmt, "thumbnail")
        val _columnIndexOfImages: Int = getColumnIndexOrThrow(_stmt, "images")
        val _columnIndexOfCachedAtMillis: Int = getColumnIndexOrThrow(_stmt, "cachedAtMillis")
        val _columnIndexOfRestockedUnits: Int = getColumnIndexOrThrow(_stmt, "restockedUnits")
        val _result: ProductEntity?
        if (_stmt.step()) {
          val _tmpId: Int
          _tmpId = _stmt.getLong(_columnIndexOfId).toInt()
          val _tmpTitle: String
          _tmpTitle = _stmt.getText(_columnIndexOfTitle)
          val _tmpDescription: String
          _tmpDescription = _stmt.getText(_columnIndexOfDescription)
          val _tmpCategory: String
          _tmpCategory = _stmt.getText(_columnIndexOfCategory)
          val _tmpBrand: String?
          if (_stmt.isNull(_columnIndexOfBrand)) {
            _tmpBrand = null
          } else {
            _tmpBrand = _stmt.getText(_columnIndexOfBrand)
          }
          val _tmpPrice: Double
          _tmpPrice = _stmt.getDouble(_columnIndexOfPrice)
          val _tmpDiscountPercentage: Double
          _tmpDiscountPercentage = _stmt.getDouble(_columnIndexOfDiscountPercentage)
          val _tmpRating: Double
          _tmpRating = _stmt.getDouble(_columnIndexOfRating)
          val _tmpStock: Int
          _tmpStock = _stmt.getLong(_columnIndexOfStock).toInt()
          val _tmpAvailabilityStatus: String?
          if (_stmt.isNull(_columnIndexOfAvailabilityStatus)) {
            _tmpAvailabilityStatus = null
          } else {
            _tmpAvailabilityStatus = _stmt.getText(_columnIndexOfAvailabilityStatus)
          }
          val _tmpThumbnail: String
          _tmpThumbnail = _stmt.getText(_columnIndexOfThumbnail)
          val _tmpImages: List<String>
          val _tmp: String
          _tmp = _stmt.getText(_columnIndexOfImages)
          _tmpImages = __converters.toStringList(_tmp)
          val _tmpCachedAtMillis: Long
          _tmpCachedAtMillis = _stmt.getLong(_columnIndexOfCachedAtMillis)
          val _tmpRestockedUnits: Int
          _tmpRestockedUnits = _stmt.getLong(_columnIndexOfRestockedUnits).toInt()
          _result =
              ProductEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpCategory,_tmpBrand,_tmpPrice,_tmpDiscountPercentage,_tmpRating,_tmpStock,_tmpAvailabilityStatus,_tmpThumbnail,_tmpImages,_tmpCachedAtMillis,_tmpRestockedUnits)
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  public override fun observeCount(): Flow<Int> {
    val _sql: String = "SELECT COUNT(*) FROM products"
    return createFlow(__db, false, arrayOf("products")) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        val _result: Int
        if (_stmt.step()) {
          val _tmp: Int
          _tmp = _stmt.getLong(0).toInt()
          _result = _tmp
        } else {
          _result = 0
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  protected override suspend fun localRestocks(ids: List<Int>): List<LocalRestock> {
    val _stringBuilder: StringBuilder = StringBuilder()
    _stringBuilder.append("SELECT id, restockedUnits FROM products WHERE id IN (")
    val _inputSize: Int = ids.size
    appendPlaceholders(_stringBuilder, _inputSize)
    _stringBuilder.append(") AND restockedUnits > 0")
    val _sql: String = _stringBuilder.toString()
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        for (_item: Int in ids) {
          _stmt.bindLong(_argIndex, _item.toLong())
          _argIndex++
        }
        val _columnIndexOfId: Int = 0
        val _columnIndexOfRestockedUnits: Int = 1
        val _result: MutableList<LocalRestock> = mutableListOf()
        while (_stmt.step()) {
          val _item_1: LocalRestock
          val _tmpId: Int
          _tmpId = _stmt.getLong(_columnIndexOfId).toInt()
          val _tmpRestockedUnits: Int
          _tmpRestockedUnits = _stmt.getLong(_columnIndexOfRestockedUnits).toInt()
          _item_1 = LocalRestock(_tmpId,_tmpRestockedUnits)
          _result.add(_item_1)
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  protected override suspend fun effectiveStock(id: Int): Int? {
    val _sql: String = "SELECT stock + restockedUnits FROM products WHERE id = ?"
    return performSuspending(__db, true, false) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, id.toLong())
        val _result: Int?
        if (_stmt.step()) {
          val _tmp: Int?
          if (_stmt.isNull(0)) {
            _tmp = null
          } else {
            _tmp = _stmt.getLong(0).toInt()
          }
          _result = _tmp
        } else {
          _result = null
        }
        _result
      } finally {
        _stmt.close()
      }
    }
  }

  protected override suspend fun addRestock(id: Int, units: Int): Int {
    val _sql: String = "UPDATE products SET restockedUnits = restockedUnits + ? WHERE id = ?"
    return performSuspending(__db, false, true) { _connection ->
      val _stmt: SQLiteStatement = _connection.prepare(_sql)
      try {
        var _argIndex: Int = 1
        _stmt.bindLong(_argIndex, units.toLong())
        _argIndex = 2
        _stmt.bindLong(_argIndex, id.toLong())
        _stmt.step()
        getTotalChangedRows(_connection)
      } finally {
        _stmt.close()
      }
    }
  }

  public companion object {
    public fun getRequiredConverters(): List<KClass<*>> = emptyList()
  }
}

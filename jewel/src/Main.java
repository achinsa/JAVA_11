from flask import Flask, request, jsonify
        from datetime import datetime
import sqlite3

app = Flask(__name__)
DB_NAME = "jewellery_shop.db"

        # ----------------- Database Setup -----------------
def init_db():
conn = sqlite3.connect(DB_NAME)
c = conn.cursor()
    c.execute('''CREATE TABLE IF NOT EXISTS products (
              id INTEGER PRIMARY KEY AUTOINCREMENT,
              name TEXT,
              category TEXT,
              price_per_gram REAL,
              making_charge REAL,
              stock REAL
)''')
        c.execute('''CREATE TABLE IF NOT EXISTS customers (
                  id INTEGER PRIMARY KEY AUTOINCREMENT,
                  name TEXT,
                  contact TEXT
)''')
        c.execute('''CREATE TABLE IF NOT EXISTS sales (
                  id INTEGER PRIMARY KEY AUTOINCREMENT,
                  customer_id INTEGER,
                  total_amount REAL,
                  date TEXT
)''')
        c.execute('''CREATE TABLE IF NOT EXISTS sale_items (
                  id INTEGER PRIMARY KEY AUTOINCREMENT,
                  sale_id INTEGER,
                  product_id INTEGER,
                  weight REAL,
                  quantity INTEGER
)''')
        c.execute('''CREATE TABLE IF NOT EXISTS expenses (
                  id INTEGER PRIMARY KEY AUTOINCREMENT,
                  reason TEXT,
                  amount REAL,
                  date TEXT
)''')
        conn.commit()
    conn.close()

init_db()

# ----------------- Helper -----------------
def query_db(query, args=(), commit=False):
conn = sqlite3.connect(DB_NAME)
c = conn.cursor()
    c.execute(query, args)
    if commit:
        conn.commit()
        conn.close()
        return
rows = c.fetchall()
    conn.close()
    return rows

# ----------------- API Routes -----------------
@app.route("/add_product", methods=["POST"])
def add_product():
p = request.json
query_db("INSERT INTO products (name, category, price_per_gram, making_charge, stock) VALUES (?, ?, ?, ?, ?)",
                 (p["name"], p["category"], p["price_per_gram"], p["making_charge"], p["stock"]), commit=True)
        return jsonify({"message": "Product added"})

@app.route("/products", methods=["GET"])
def get_products():
rows = query_db("SELECT * FROM products")
    return jsonify(rows)

@app.route("/add_customer", methods=["POST"])
def add_customer():
c = request.json
query_db("INSERT INTO customers (name, contact) VALUES (?, ?)", (c["name"], c["contact"]), commit=True)
        return jsonify({"message": "Customer added"})

@app.route("/add_sale", methods=["POST"])
def add_sale():
s = request.json
        date = datetime.now().strftime("%Y-%m-%d %H:%M:%S")
    # Insert sale record
query_db("INSERT INTO sales (customer_id, total_amount, date) VALUES (?, ?, ?)",
                 (s["customer_id"], 0, date), commit=True)

        # Get sale_id
sale_id = query_db("SELECT last_insert_rowid()")[0][0]
total_amount = 0

        for item in s["items"]:
product = query_db("SELECT * FROM products WHERE id=?", (item["product_id"],))
        if not product:
        return jsonify({"error": "Product not found"}), 400
product = product[0]
        if product[5] < item["quantity"]:  # stock check
            return jsonify({"error": "Not enough stock"}), 400

cost = (product[3] * item["weight"]) + product[4]
total_amount += cost

        # Insert sale item
query_db("INSERT INTO sale_items (sale_id, product_id, weight, quantity) VALUES (?, ?, ?, ?)",
                 (sale_id, item["product_id"], item["weight"], item["quantity"]), commit=True)

        # Update stock
query_db("UPDATE products SET stock = stock - ? WHERE id=?", (item["quantity"], item["product_id"]), commit=True)

        # Update total sale amount
query_db("UPDATE sales SET total_amount=? WHERE id=?", (total_amount, sale_id), commit=True)
        return jsonify({"message": "Sale recorded", "sale_id": sale_id, "total_amount": total_amount})

@app.route("/sales", methods=["GET"])
def get_sales():
rows = query_db("SELECT * FROM sales")
    return jsonify(rows)

@app.route("/add_expense", methods=["POST"])
def add_expense():
e = request.json
        date = datetime.now().strftime("%Y-%m-%d %H:%M:%S")
query_db("INSERT INTO expenses (reason, amount, date) VALUES (?, ?, ?)",
                 (e["reason"], e["amount"], date), commit=True)
        return jsonify({"message": "Expense added"})

@app.route("/report/monthly", methods=["GET"])
def monthly_report():
month = datetime.now().strftime("%Y-%m")
sales = query_db("SELECT SUM(total_amount) FROM sales WHERE date LIKE ?", (f"{month}%",))
expenses = query_db("SELECT SUM(amount) FROM expenses WHERE date LIKE ?", (f"{month}%",))
sales_total = sales[0][0] if sales[0][0] else 0
expenses_total = expenses[0][0] if expenses[0][0] else 0
profit = sales_total - expenses_total
    return jsonify({"month": month, "sales": sales_total, "expenses": expenses_total, "profit": profit})

        if __name__ == "__main__":
        app.run(debug=True)

# API Endpoints Documentation

## 1. Product Endpoints

### **1.1 Add a New Product**

- **Endpoint:** `POST /api/products`
- **Request Body:**
    ```json
    {
        "productId": 1,
        "name": "Signature Blend",
        "description": "A rich, full-bodied coffee with notes of dark chocolate and black cherry.",
        "price": 12.99,
        "region": "Central America",
        "weight": 500,
        "flavorProfile": ["Dark Chocolate", "Black Cherry"],
        "grindOption": ["Whole Bean", "Cafetiere", "Filter", "Espresso"],
        "roastLevel": 3,
        "imageUrl": "https://example.com/signature-blend.webp"
    }
    ```

### **1.2 Get All Products**

- **Endpoint:** `GET /api/products`

### **1.3 Get a Product by ID**

- **Endpoint:** `GET /api/products/{id}`

### **1.4 Update a Product**

- **Endpoint:** `PUT /api/products/{id}`
- **Request Body:**
    ```json
    {
        "productId": 1,
        "name": "Signature Blend Updated",
        "description": "Updated description.",
        "price": 13.99,
        "region": "Central America",
        "weight": 500,
        "flavorProfile": ["Dark Chocolate"],
        "grindOption": ["Whole Bean", "Cafetiere"],
        "roastLevel": 4,
        "imageUrl": "https://example.com/signature-blend-updated.webp"
    }
    ```

### **1.5 Delete a Product**

- **Endpoint:** `DELETE /api/products/{id}`

---

## 2. Wishlist Endpoints

### **2.1 Add a Wishlist**

- **Endpoint:** `POST /api/wishlists`
- **Request Body:**
    ```json
    {
        "userId": "user123",
        "items": [
            {
                "productId": 1,
                "name": "Signature Blend",
                "description": "A rich, full-bodied coffee with notes of dark chocolate and black cherry.",
                "price": 12.99,
                "region": "Central America",
                "weight": 500,
                "flavorProfile": ["Dark Chocolate", "Black Cherry"],
                "grindOption": ["Whole Bean", "Cafetiere", "Filter", "Espresso"],
                "roastLevel": 3,
                "imageUrl": "https://example.com/signature-blend.webp"
            }
        ]
    }
    ```

### **2.2 Get All Wishlists**

- **Endpoint:** `GET /api/wishlists`

### **2.3 Get a Wishlist by ID**

- **Endpoint:** `GET /api/wishlists/{id}`

### **2.4 Delete a Wishlist**

- **Endpoint:** `DELETE /api/wishlists/{id}`

---

## 3. Cart Endpoints

### **3.1 Add a Cart**

- **Endpoint:** `POST /api/carts`
- **Request Body:**
    ```json
    {
        "userId": "user123",
        "items": [
            {
                "product": {
                    "productId": 1,
                    "name": "Signature Blend",
                    "description": "A rich, full-bodied coffee with notes of dark chocolate and black cherry.",
                    "price": 12.99,
                    "region": "Central America",
                    "weight": 500,
                    "flavorProfile": ["Dark Chocolate", "Black Cherry"],
                    "grindOption": ["Whole Bean", "Cafetiere", "Filter", "Espresso"],
                    "roastLevel": 3,
                    "imageUrl": "https://example.com/signature-blend.webp"
                },
                "quantity": 2
            }
        ]
    }
    ```

### **3.2 Get All Carts**

- **Endpoint:** `GET /api/carts`

### **3.3 Get a Cart by ID**

- **Endpoint:** `GET /api/carts/{id}`

### **3.4 Delete a Cart**

- **Endpoint:** `DELETE /api/carts/{id}`

---

## 4. Order Endpoints

### **4.1 Add an Order**

- **Endpoint:** `POST /api/orders`
- **Request Body:**
    ```json
    {
        "userId": "user123",
        "items": [
            {
                "product": {
                    "productId": 1,
                    "name": "Signature Blend",
                    "description": "A rich, full-bodied coffee with notes of dark chocolate and black cherry.",
                    "price": 12.99,
                    "region": "Central America",
                    "weight": 500,
                    "flavorProfile": ["Dark Chocolate", "Black Cherry"],
                    "grindOption": ["Whole Bean", "Cafetiere", "Filter", "Espresso"],
                    "roastLevel": 3,
                    "imageUrl": "https://example.com/signature-blend.webp"
                },
                "quantity": 2
            }
        ],
        "total": 25.98,
        "status": "Pending",
        "email": "user123@example.com"
    }
    ```

### **4.2 Get All Orders**

- **Endpoint:** `GET /api/orders`

### **4.3 Get an Order by ID**

- **Endpoint:** `GET /api/orders/{id}`

### **4.4 Update Order Status**

- **Endpoint:** `PUT /api/orders/{id}`
- **Request Body:**
    ```json
    {
        "status": "Completed"
    }
    ```

### **4.5 Delete an Order**

- **Endpoint:** `DELETE /api/orders/{id}`

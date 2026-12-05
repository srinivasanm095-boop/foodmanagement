
const url = "http://localhost:3017/api/food-items";

let form = document.getElementById("foodForm");

async function getFoods() {
    try {
        let response = await fetch(url);

        if (!response.ok) {
            throw new Error("Failed to get food items");
        }

        let foods = await response.json();
        let table = document.getElementById("foodTable");

        table.innerHTML = "";

        foods.forEach(food => {
            table.innerHTML += `
                <tr>
                    <td>${food.foodId}</td>
                    <td>${food.foodName || ""}</td>
                    <td>${food.category || ""}</td>
                    <td>${food.price || 0}</td>
                    <td>${food.description || ""}</td>
                    <td>${food.isAvailable ? "Yes" : "No"}</td>
                    <td>
                        <button class="edit" onclick="editFood(${food.foodId})">Edit</button>
                        <button class="delete" onclick="deleteFood(${food.foodId})">Delete</button>
                    </td>
                </tr>
            `;
        });

    } catch (error) {
        alert(error.message);
    }
}

form.addEventListener("submit", async function(event) {
    event.preventDefault();

    let id = document.getElementById("foodId").value;

    let food = {
        foodName: document.getElementById("foodName").value,
        category: document.getElementById("category").value,
        price: Number(document.getElementById("price").value),
        description: document.getElementById("description").value,
        isAvailable: document.getElementById("isAvailable").checked
    };

    try {
        let response = await fetch(id ? url + "/" + id : url, {
            method: id ? "PUT" : "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(food)
        });

        if (!response.ok) {
            throw new Error("Failed to save food");
        }

        alert(id ? "Food Updated Successfully" : "Food Added Successfully");

        resetForm();
        getFoods();

    } catch (error) {
        alert(error.message);
    }
});

async function editFood(id) {
    try {
        let response = await fetch(url + "/" + id);

        if (!response.ok) {
            throw new Error("Food not found");
        }

        let food = await response.json();

        document.getElementById("foodId").value = food.foodId;
        document.getElementById("foodName").value = food.foodName || "";
        document.getElementById("category").value = food.category || "";
        document.getElementById("price").value = food.price ?? "";
        document.getElementById("description").value = food.description || "";
        document.getElementById("isAvailable").checked = food.isAvailable;

        document.getElementById("submitBtn").innerText = "Update Food";

    } catch (error) {
        alert(error.message);
    }
}

async function deleteFood(id) {
    if (confirm("Are you sure you want to delete?")) {
        try {
            let response = await fetch(url + "/" + id, {
                method: "DELETE"
            });

            if (!response.ok) {
                throw new Error("Failed to delete food");
            }

            alert("Food Deleted Successfully");
            getFoods();

        } catch (error) {
            alert(error.message);
        }
    }
}

function resetForm() {
    form.reset();
    document.getElementById("foodId").value = "";
    document.getElementById("submitBtn").innerText = "Add Food";
}

getFoods();

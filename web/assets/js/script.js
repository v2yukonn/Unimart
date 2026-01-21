let searchTerm = '';
let activeCategory = 'All';
let activeSort = 'default';     // NEW
let activeCondition = 'All';    // NEW

document.addEventListener('DOMContentLoaded', () => {
    if (typeof items !== 'undefined') {
        renderItems();
    }

    const searchInput = document.getElementById('search-input');
    if (searchInput) {
        searchInput.addEventListener('input', (e) => {
            searchTerm = e.target.value;
            renderItems();
        });
    }
});

// NEW: Toggle the visibility of the filter menu
function toggleFilterMenu() {
    const menu = document.getElementById('filter-menu');
    menu.classList.toggle('show');
}

// NEW: Close menu if clicking outside of it
document.addEventListener('click', function(event) {
    const filterWrapper = document.querySelector('.filter-dropdown-wrapper');
    const menu = document.getElementById('filter-menu');
    if (filterWrapper && !filterWrapper.contains(event.target)) {
        menu.classList.remove('show');
    }
});

function setCategory(cat) {
    activeCategory = cat;
    
    const buttons = document.querySelectorAll('.category-pills .pill');
    buttons.forEach(btn => {
        if (btn.textContent === cat) {
            btn.classList.remove('inactive');
            btn.classList.add('active');
        } else {
            btn.classList.remove('active');
            btn.classList.add('inactive');
        }
    });

    renderItems();
}

// NEW: Setter for Sorting
function setSort(sortType) {
    activeSort = sortType;
    renderItems();
}

// NEW: Setter for Condition
function setCondition(cond) {
    activeCondition = cond;
    renderItems();
}

function renderItems() {
    const grid = document.getElementById('items-grid');
    const emptyState = document.getElementById('empty-state');
    
    if (!grid) return; 

    // 1. FILTERING
    let filtered = items.filter(item => {
        const matchesSearch = item.name.toLowerCase().includes(searchTerm.toLowerCase());
        const matchesCategory = activeCategory === 'All' || item.category === activeCategory;
        const matchesCondition = activeCondition === 'All' || item.condition === activeCondition; // New Logic
        
        return matchesSearch && matchesCategory && matchesCondition;
    });

    // 2. SORTING (New Logic)
    if (activeSort === 'lowToHigh') {
        filtered.sort((a, b) => a.price - b.price);
    } else if (activeSort === 'highToLow') {
        filtered.sort((a, b) => b.price - a.price);
    } else {
        // Default: Sort by ID (newest items usually have higher IDs, so let's reverse ID to show newest first)
        filtered.sort((a, b) => b.id - a.id);
    }

    // 3. RENDERING
    if (filtered.length === 0) {
        grid.innerHTML = '';
        if (emptyState) emptyState.style.display = 'block';
    } else {
        if (emptyState) emptyState.style.display = 'none';
        
        grid.innerHTML = filtered.map(item => `
            <div class="card">
                <div class="card-img-placeholder">
                    ${item.image && item.image !== "null" ? `<img src="${item.image}" style="width:100%; height:100%; object-fit:cover; border-radius:8px;">` : `<i class="far fa-image"></i>`}
                </div>
                
                <h3 class="card-title">${item.name}</h3>
                
                <p style="font-size: 0.85rem; color: #888; margin-bottom: 8px; display:flex; align-items:center; gap:5px;">
                    <i class="fas fa-user-circle"></i> ${item.seller}
                </p>
                
                <div class="tags">
                    <span class="tag tag-gray">${item.category}</span>
                    <span class="tag tag-orange">${item.condition}</span>
                </div>
                
                <div class="card-footer">
                    <span class="price">RM${item.price.toFixed(2)}</span>
                    <button onclick="addToCart(${item.id}, event)" class="add-cart-btn">
                        <i class="fas fa-shopping-cart"></i>
                    </button>
                </div>
            </div>
        `).join('');
    }
}


function addToCart(itemId, event) {
    event.stopPropagation();
    window.location.href = "cart?action=add&id=" + itemId;
}
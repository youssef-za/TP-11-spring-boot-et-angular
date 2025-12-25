import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { ProductService } from '../../services/products/product.service';
import { CategoryService } from '../../services/categories/category.service';
import { Product } from '../../models/product.model';
import { Category } from '../../models/category.model';

@Component({
  selector: 'app-product-list',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './product-list.component.html',
  styleUrl: './product-list.component.css'
})
export class ProductListComponent implements OnInit {
  products: Product[] = [];
  categories: Category[] = [];
  categoryMap: Map<number, string> = new Map();

  constructor(
    private productService: ProductService,
    private categoryService: CategoryService,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.loadCategories();
    this.loadProducts();
  }

  loadCategories(): void {
    this.categoryService.list().subscribe({
      next: (data) => {
        this.categories = data;
        data.forEach(cat => {
          if (cat.id) {
            this.categoryMap.set(cat.id, cat.name);
          }
        });
      },
      error: (error) => {
        console.error('Error loading categories:', error);
      }
    });
  }

  loadProducts(): void {
    this.productService.list().subscribe({
      next: (data) => {
        this.products = data;
      },
      error: (error) => {
        console.error('Error loading products:', error);
      }
    });
  }

  getCategoryName(categoryId: number): string {
    return this.categoryMap.get(categoryId) || 'Unknown';
  }

  formatPrice(price: number): string {
    return `${price.toFixed(2)} MAD`;
  }

  edit(id: number | undefined): void {
    if (id) {
      this.router.navigate(['/products/edit', id]);
    }
  }

  delete(id: number | undefined): void {
    if (id && confirm('Are you sure you want to delete this product?')) {
      this.productService.delete(id).subscribe({
        next: () => {
          this.loadProducts();
        },
        error: (error) => {
          console.error('Error deleting product:', error);
          alert('Error deleting product');
        }
      });
    }
  }

  addNew(): void {
    this.router.navigate(['/products/add']);
  }
}


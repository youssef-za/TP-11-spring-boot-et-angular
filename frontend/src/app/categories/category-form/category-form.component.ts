import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { Router, ActivatedRoute } from '@angular/router';
import { CategoryService } from '../../services/categories/category.service';
import { Category } from '../../models/category.model';

@Component({
  selector: 'app-category-form',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './category-form.component.html',
  styleUrl: './category-form.component.css'
})
export class CategoryFormComponent implements OnInit {
  categoryForm: FormGroup;
  isEditMode = false;
  categoryId: number | null = null;

  constructor(
    private fb: FormBuilder,
    private categoryService: CategoryService,
    private router: Router,
    private route: ActivatedRoute
  ) {
    this.categoryForm = this.fb.group({
      name: ['', Validators.required],
      description: ['']
    });
  }

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.isEditMode = true;
      this.categoryId = +id;
      this.loadCategory(this.categoryId);
    }
  }

  loadCategory(id: number): void {
    this.categoryService.get(id).subscribe({
      next: (category) => {
        this.categoryForm.patchValue({
          name: category.name,
          description: category.description || ''
        });
      },
      error: (error) => {
        console.error('Error loading category:', error);
        alert('Error loading category');
        this.router.navigate(['/categories']);
      }
    });
  }

  onSubmit(): void {
    if (this.categoryForm.valid) {
      const category: Category = this.categoryForm.value;

      if (this.isEditMode && this.categoryId) {
        this.categoryService.update(this.categoryId, category).subscribe({
          next: () => {
            this.router.navigate(['/categories']);
          },
          error: (error) => {
            console.error('Error updating category:', error);
            alert('Error updating category');
          }
        });
      } else {
        this.categoryService.create(category).subscribe({
          next: () => {
            this.router.navigate(['/categories']);
          },
          error: (error) => {
            console.error('Error creating category:', error);
            alert('Error creating category');
          }
        });
      }
    }
  }

  cancel(): void {
    this.router.navigate(['/categories']);
  }
}


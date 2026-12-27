import { DatePipe } from '@angular/common';
import { HttpErrorResponse } from '@angular/common/http';
import { Component, OnInit, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatDialog, MatDialogModule } from '@angular/material/dialog';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { MatPaginatorModule, PageEvent } from '@angular/material/paginator';
import { MatSelectModule } from '@angular/material/select';
import { MatTableModule } from '@angular/material/table';
import { MatTooltipModule } from '@angular/material/tooltip';
import { RouterModule } from '@angular/router';

import { ContactDTO } from '../model/ContactDTO';
import { ContactFilter } from '../model/contact-filter';
import { PageResponse } from '../model/page-response';
import { ContactService } from '../services/contact.service';
import { MessageService } from '../services/message.service';
import { ConfirmDialogComponent } from '../shared/components/confirm-dialog/confirm-dialog.component';

@Component({
  selector: 'app-contact-list',
  standalone: true,
  imports: [
    DatePipe,
    RouterModule,
    ReactiveFormsModule,
    MatFormFieldModule,
    MatInputModule,
    MatSelectModule,
    MatTableModule,
    MatPaginatorModule,
    MatButtonModule,
    MatCardModule,
    MatIconModule,
    MatDialogModule,
    MatTooltipModule
  ],
  templateUrl: './contact-list.component.html',
  styleUrl: './contact-list.component.scss'
})
export default class ContactListComponent implements OnInit {

  private contactService = inject(ContactService);
  private dialog = inject(MatDialog);
  private messageService = inject(MessageService);
  private fb = inject(FormBuilder);

  contacts: ContactDTO[] = [];
  displayedColumns: string[] = ['id', 'name', 'email', 'createdAt', 'actions'];

  filterForm = this.fb.nonNullable.group({
    // filter: [''],
    name: [''],
    email: [''],
    uf: [''],
    localidade: ['']
  });

  appliedFilter: ContactFilter = {};

  readonly ufs = [
    'AC', 'AL', 'AP', 'AM', 'BA', 'CE', 'DF', 'ES', 'GO', 'MA',
    'MT', 'MS', 'MG', 'PA', 'PB', 'PR', 'PE', 'PI', 'RJ', 'RN',
    'RS', 'RO', 'RR', 'SC', 'SP', 'SE', 'TO'
  ];

  totalElements = 0;
  pageSize = 10;
  pageIndex = 0;
  sort = 'name,asc';

  ngOnInit(): void {
    this.loadAll();
  }

  onSearchSubmit(): void {
    this.appliedFilter = this.normalizeFormFilter();
    this.pageIndex = 0;
    this.loadAll(0, this.pageSize, this.sort, this.appliedFilter);
  }

  clearFilters(): void {
    this.filterForm.reset({
      name: '',
      email: '',
      uf: '',
      localidade: ''
    });
    this.appliedFilter = {};
    this.pageIndex = 0;
    this.loadAll(0, this.pageSize, this.sort, {});
  }

  hasActiveFilter(): boolean {
    return Boolean(
      this.appliedFilter.name ||
      this.appliedFilter.email ||
      this.appliedFilter.uf ||
      this.appliedFilter.localidade
    );
  }

  private normalizeFormFilter(): ContactFilter {
    const form = this.filterForm.value;
    const name = form.name?.trim();
    const email = form.email?.trim();
    const uf = form.uf?.trim().toUpperCase();
    const localidade = form.localidade?.trim();

    return {
      ...(name ? { name } : {}),
      ...(email ? { email } : {}),
      ...(uf ? { uf } : {}),
      ...(localidade ? { localidade } : {})
    };
  }

  loadAll(
    page = this.pageIndex,
    size = this.pageSize,
    sort = this.sort,
    criteria: ContactFilter = this.appliedFilter
  ): void {
    this.contactService.list(page, size, sort, criteria).subscribe({
      next: (response: PageResponse<ContactDTO>) => {
        this.contacts = response.content;
        this.totalElements = response.totalElements;
        this.pageIndex = response.number;
        this.pageSize = response.size;
      },
      error: (err: HttpErrorResponse) => {
        console.error('Erro ao carregar contatos', err);
      }
    });
  }

  onPageChange(event: PageEvent): void {
    this.pageIndex = event.pageIndex;
    this.pageSize = event.pageSize;
    this.loadAll(this.pageIndex, this.pageSize, this.sort, this.appliedFilter);
  }

  delete(contact: ContactDTO): void {
    this.contactService.delete(contact.id).subscribe({
      next: () => {
        this.messageService.successMessage();
        const isLastItemOnPage = this.contacts.length === 1 && this.pageIndex > 0;
        const nextPage = isLastItemOnPage ? this.pageIndex - 1 : this.pageIndex;
        this.loadAll(nextPage, this.pageSize, this.sort, this.appliedFilter);
      },
      error: (erro: HttpErrorResponse) => {
        this.messageService.errorMessage();
        console.error(erro.error);
      }
    });
  }

  confirmDelete(contact: ContactDTO): void {
    const dialogRef = this.dialog.open(ConfirmDialogComponent, {
      width: '430px',
      data: {
        title: 'Confirmar exclusão',
        message: `Deseja realmente excluir ${contact.name}?`
      }
    });

    dialogRef.afterClosed().subscribe((result: boolean) => {
      if (result) {
        this.delete(contact);
      }
    });
  }

}

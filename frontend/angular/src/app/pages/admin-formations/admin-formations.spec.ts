import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AdminFormations } from './admin-formations';

describe('AdminFormations', () => {
  let component: AdminFormations;
  let fixture: ComponentFixture<AdminFormations>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [AdminFormations],
    }).compileComponents();

    fixture = TestBed.createComponent(AdminFormations);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
